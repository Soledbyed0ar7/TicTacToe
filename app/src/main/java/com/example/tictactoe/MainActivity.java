package com.example.tictactoe;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button btn1p1;
    Button btn2p1;
    Button btn3p1;
    Button btn1p2;
    Button btn2p2;
    Button btn3p2;
    Button btn1p3;
    Button btn2p3;
    Button btn3p3;
    boolean ex=true;
    int[][] xadrez;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            btn1p1=findViewById(R.id.btn1p1);
            btn2p1=findViewById(R.id.btn2p1);
            btn3p1=findViewById(R.id.btn3p1);
            btn1p2=findViewById(R.id.btn1p2);
            btn2p2=findViewById(R.id.btn2p2);
            btn3p2=findViewById(R.id.btn3p2);
            btn1p3=findViewById(R.id.btn1p3);
            btn2p3=findViewById(R.id.btn2p3);
            btn3p3=findViewById(R.id.btn3p3);
            xadrez= new int[3][3];
            xadrez[0][0]=0;
            xadrez[1][0]=0;
            xadrez[2][0]=0;
            xadrez[0][1]=0;
            xadrez[1][1]=0;
            xadrez[2][1]=0;
            xadrez[0][2]=0;
            xadrez[1][2]=0;
            xadrez[2][2]=0;
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void apagar(){
        xadrez[0][0]=0;
        xadrez[1][0]=0;
        xadrez[2][0]=0;
        xadrez[0][1]=0;
        xadrez[1][1]=0;
        xadrez[2][1]=0;
        xadrez[0][2]=0;
        xadrez[1][2]=0;
        xadrez[2][2]=0;
        btn1p1.setText("");
        btn2p1.setText("");
        btn3p1.setText("");
        btn1p2.setText("");
        btn2p2.setText("");
        btn3p2.setText("");
        btn1p3.setText("");
        btn2p3.setText("");
        btn3p3.setText("");
    }
    public void btnapagar(View v){
        apagar();
    }
    public boolean verx(){

        int j=0;
        for(int i=0;i<3;i++){
            if (xadrez[0][i]==1){
                j++;
                if(j==3){
                    return true;
                }
            }
            else {
                j=0;
            }
        }
        j=0;
        for(int i=0;i<3;i++){
            if (xadrez[1][i]==1){
                j++;
                if(j==3){
                    return true;
                }
            }
            else {
                j=0;
            }
        }
        j=0;
        for(int i=0;i<3;i++){
            if (xadrez[2][i]==1){
                j++;
                if(j==3){
                    return true;
                }
            }
            else {
                j=0;
            }
        }
        j=0;
        for(int i=0;i<3;i++){
            if (xadrez[i][0]==1){
                j++;
                if(j==3){
                    return true;
                }
            }
            else {
                j=0;
            }
        }
        j=0;
        for(int i=0;i<3;i++){
            if (xadrez[i][1]==1){
                j++;
                if(j==3){
                    return true;
                }
            }
            else {
                j=0;
            }
        }
        j=0;
        for(int i=0;i<3;i++){
            if (xadrez[i][2]==1){
                j++;
                if(j==3){
                    return true;
                }
            }
            else {
                j=0;
            }
        }
        if(xadrez[0][0]==1&&xadrez[1][1]==1&&xadrez[2][2]==1){
            return true;
        }
        if(xadrez[2][0]==1&&xadrez[1][1]==1&&xadrez[0][2]==1){
            return true;
        }
        return false;
    }
    public boolean very(){
        boolean bo=true;
        int j=0;
        for(int i=0;i<3;i++){
            if (xadrez[0][i]==2){
                j++;
                if(j==3){
                    return true;
                }
            }
            else {
                j=0;
            }
        }
        j=0;
        for(int i=0;i<3;i++){
            if (xadrez[1][i]==2){
                j++;
                if(j==3){
                    return true;
                }
            }
            else {
                j=0;
            }
        }
        j=0;
        for(int i=0;i<3;i++){
            if (xadrez[2][i]==2){
                j++;
                if(j==3){
                    return true;
                }
            }
            else {
                j=0;
            }
        }
        j=0;
        for(int i=0;i<3;i++){
            if (xadrez[i][0]==2){
                j++;
                if(j==3){
                    return true;
                }
            }
            else {
                j=0;
            }
        }
        j=0;
        for(int i=0;i<3;i++){
            if (xadrez[i][1]==2){
                j++;
                if(j==3){
                    return true;
                }
            }
            else {
                j=0;
            }
        }
        j=0;
        for(int i=0;i<3;i++){
            if (xadrez[i][2]==2){
                j++;
                if(j==3){
                    return true;
                }
            }
            else {
                j=0;
            }
        }
        if(xadrez[0][0]==2&&xadrez[1][1]==2&&xadrez[2][2]==2){
            return true;
        }
        if(xadrez[2][0]==2&&xadrez[1][1]==2&&xadrez[0][2]==2){
            return true;
        }
        return false;
    }
    public void xm(Button b,int x,int y){
        if(xadrez[x][y]==0){
            xadrez[x][y]=1;
            b.setText("X");
            this.ex=false;
        }

    }
    public void ym(Button b,int x,int y){
        if(xadrez[x][y]==0){
            xadrez[x][y]=2;
            b.setText("O");
            this.ex=true;
        }
    }
    public void btn1p1m(View v){
        if (ex==true){
            xm(btn1p1,0,0);
            if(verx()){
                Toast.makeText(this, "O X ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }

        }
        else{
            ym(btn1p1,0,0);
            if(very()){
                Toast.makeText(this, "O Y ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }
        }
    }
    public void btn2p1m(View v){
        if (ex==true){
            xm(btn2p1,1,0);
            if(verx()){
                Toast.makeText(this, "O X ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }

        }
        else{
            ym(btn2p1,1,0);
            if(very()){
                Toast.makeText(this, "O Y ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }
        }
    }
    public void btn3p1m(View v){
        if (ex==true){
            xm(btn3p1,2,0);
            if(verx()){
                Toast.makeText(this, "O X ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }

        }
        else{
            ym(btn3p1,2,0);
            if(very()){
                Toast.makeText(this, "O Y ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }
        }
    }

    public void btn1p2m(View v){
        if (ex==true){
            xm(btn1p2,0,1);
            if(verx()){
                Toast.makeText(this, "O X ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }

        }
        else{
            ym(btn1p2,0,1);
            if(very()){
                Toast.makeText(this, "O Y ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }
        }
    }
    public void btn2p2m(View v){
        if (ex==true){
            xm(btn2p2,1,1);
            if(verx()){
                Toast.makeText(this, "O X ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }

        }
        else{
            ym(btn2p2,1,1);
            if(very()){
                Toast.makeText(this, "O Y ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }
        }
    }
    public void btn3p2m(View v){
        if (ex==true){
            xm(btn3p2,2,1);
            if(verx()){
                Toast.makeText(this, "O X ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }

        }
        else{
            ym(btn3p2,2,1);
            if(very()){
                Toast.makeText(this, "O Y ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }
        }
    }




    public void btn1p3m(View v){
        if (ex==true){
            xm(btn1p3,0,2);
            if(verx()){
                Toast.makeText(this, "O X ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }

        }
        else{
            ym(btn1p3,0,2);
            if(very()){
                Toast.makeText(this, "O Y ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }
        }
    }
    public void btn2p3m(View v){
        if (ex==true){
            xm(btn2p3,1,2);
            if(verx()){
                Toast.makeText(this, "O X ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }

        }
        else{
            ym(btn2p3,1,2);
            if(very()){
                Toast.makeText(this, "O Y ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }
        }
    }
    public void btn3p3m(View v){
        if (ex==true){
            xm(btn3p3,2,2);
            if(verx()){
                Toast.makeText(this, "O X ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }

        }
        else{
            ym(btn3p3,2,2);
            if(very()){
                Toast.makeText(this, "O Y ganhou", Toast.LENGTH_SHORT).show();
                apagar();
            }
        }
    }
}