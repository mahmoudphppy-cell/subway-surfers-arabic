package com.mahmoud.subwaysurfers;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

 private TextView tvScore;
 private Button btnLeft, btnJump, btnRight;
 private int score = 0;
 private int lane = 1; // 0=يسار, 1=وسط, 2=يمين

 @Override
 protected void onCreate(Bundle savedInstanceState) {
 super.onCreate(savedInstanceState);
 setContentView(R.layout.activity_main);

 tvScore = findViewById(R.id.tvScore);
 btnLeft = findViewById(R.id.btnLeft);
 btnJump = findViewById(R.id.btnJump);
 btnRight = findViewById(R.id.btnRight);

 btnLeft.setOnClickListener(new View.OnClickListener() {
 @Override
 public void onClick(View v) {
 if (lane > 0) {
 lane--;
 updateLane();
 }
 }
 });

 btnRight.setOnClickListener(new View.OnClickListener() {
 @Override
 public void onClick(View v) {
 if (lane < 2) {
 lane++;
 updateLane();
 }
 }
 });

 btnJump.setOnClickListener(new View.OnClickListener() {
 @Override
 public void onClick(View v) {
 score += 10;
 tvScore.setText("النقاط: " + score);
 Toast.makeText(MainActivity.this, "قفز! +10 نقاط",
 Toast.LENGTH_SHORT).show();
 }
 });
 }

 private void updateLane() {
 String laneName = "";
 switch (lane) {
 case 0: laneName = "يسار"; break;
 case 1: laneName = "وسط"; break;
 case 2: laneName = "يمين"; break;
 }
 Toast.makeText(this, "المسار: " + laneName,
 Toast.LENGTH_SHORT).show();
 }
}
