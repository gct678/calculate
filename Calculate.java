package 练手;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
//import javax.script.ScriptException;
import javax.swing.*;



public class Calculate extends Frame{
    private String expression = "";

    public Calculate(){

        super("计算器");
        this.setSize(400,300);
        this.setLocation(400,300);
        this.setLayout(new BorderLayout(5, 5));

        JTextField display = new JTextField();
        display.setEditable(false); // 只读，只能通过代码修改
        display.setHorizontalAlignment(JTextField.RIGHT); // 文本右对齐
        display.setFont(new Font("微软雅黑", Font.BOLD, 24)); // 放大加粗字体
        this.add(display, BorderLayout.NORTH);


        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 5, 5));

        String[] buttons = {
                "MC", "MR", "M+", "M-",
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+"
        };


        // 创建并添加按钮
        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("微软雅黑", Font.PLAIN, 16)); // 按钮字体
            buttonPanel.add(btn);
            btn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if(text.equals("MR")||text.equals("M+")||text.equals("M-")||text.equals("MC")){
                        return;
                    }

                    if (text.equals("=")) {
                        System.out.println("当前表达式：" + expression);
                        try {
                            // 调用 JavaScript 引擎解析表达式（简单高效）
                            ScriptEngine engine = new ScriptEngineManager().getEngineByName("Graal.js");
                            Object result = engine.eval(expression);
                            // 显示结果（可选择保留原表达式或直接显示结果）
                            display.setText(expression + "=" + result);
                            // 重置表达式，方便下次输入
                            expression = "";
                        } catch (Exception ex) {
                            display.setText("表达式错误");
                            ex.printStackTrace();
                            expression="";
                        }
                        return;
                    }
                    expression+=text;
                    display.setText(expression);
                }
            });
        }
        this.add(buttonPanel, BorderLayout.CENTER);

        this.setVisible(true);
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                System.exit(0);
            }
        });
    }

    public static void main(String[] agrs){
        new Calculate();
    }

}
