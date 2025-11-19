package 练手;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class AddFrame extends Frame{
    public AddFrame(){
        super("计算器");
        this.setSize(800,100);
        this.setLocation(300,200);
        this.setLayout(new FlowLayout());

        JTextField input1=new JTextField("",8);
        JTextField input2=new JTextField("",8);
        JTextField result=new JTextField(8);
        result.setEditable(false);
        input1.setHorizontalAlignment(JTextField.CENTER);
        input2.setHorizontalAlignment(JTextField.CENTER);
        result.setHorizontalAlignment(JTextField.CENTER);

        JComboBox<String> operatorBox = new JComboBox<>();
        operatorBox.addItem("+");
        operatorBox.addItem("-");
        operatorBox.addItem("*");
        operatorBox.addItem("/");
        operatorBox.setSelectedIndex(1);

        Button equalBtn=new Button("=");
        this.add(input1);
        this.add(operatorBox);
        this.add(input2);
        this.add(equalBtn);
        this.add(result);

        equalBtn.addActionListener(new ActionListener(){
            @Override
                    public void actionPerformed(ActionEvent e){
                try{
                    double num1 = Double.parseDouble(input1.getText().trim());
                    double num2 = Double.parseDouble(input2.getText().trim());
                    String operator=(String)operatorBox.getSelectedItem();
                    if(operator=="/" &&num2==0){
                        result.setText("除数不能为0");
                        return;
                    }
                    double res = switch (operator) {
                        case "+" -> num1 + num2;
                        case "-" -> num1 - num2;
                        case "*" -> num1 * num2;
                        case "/" -> num1 / num2;
                        default -> 0;
                    };
                    result.setText(String.valueOf(res));
                }
                catch(NumberFormatException ex){
                    result.setText("请输入有效数字");
                }
            }
        });
        this.addWindowListener(new WindowAdapter() {
            @Override
                    public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });
        this.setVisible(true);
    }
    public static void main(String[] arg){
        new AddFrame();
    }
}
