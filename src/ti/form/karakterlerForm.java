package ti.form;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.*;

public class karakterlerForm extends javax.swing.JPanel {
    private int value34 = 0; // Sayısal değerler
    private int value39 = 0;
    private int value44 = 0;
    public karakterlerForm() {
        initComponents();
        setOpaque(false);
        setBackground(new Color(255, 40, 90));
        init();
    }
    
    private void init() {
        panelShadow25.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                showDisneyChannelImages();
                
            }
        });
        
        panelShadow30.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                showCartoonNetworkImages();

            }
        });
        
        panelShadow31.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                showPixarImages();
                
            }
        });
        /////////////////////////////////////////////////////
        
        panelShadow26.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                showAdventureTime();
            }
        });
        
        
        panelShadow36.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                showCars();
            }
        });
        
        panelShadow27.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                showGravityFalls();
            }
        });
        
        panelShadow29.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                showInsideOut();
            }
        });
        
        panelShadow32.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                showKimPossible();
            }
        });
        
        panelShadow34.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                showOwlHouse();
            }
        });
        
        panelShadow37.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                showPandF();
            }
        });
        
        panelShadow39.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                showRegularShow();
            }
        });
        
        panelShadow38.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                showToyStory();
            }
        });
    }
    
    private void showCartoonNetworkImages() {
        jLabel20.setIcon(new ImageIcon(getClass().getResource("/ti/images/kimpossiblelogosiyah.png")));
        jLabel19.setIcon(new ImageIcon(getClass().getResource("/ti/images/regularshowsiyah.png")));
        jLabel21.setIcon(new ImageIcon(getClass().getResource("/ti/images/adventuretimelogosiyah.png")));
    
        jLabel1.setText("Kim Possible");
        jLabel3.setText("Regular Show");
        jLabel4.setText("Adventure Time");
        
       
    }

    private void showDisneyChannelImages() {
        jLabel20.setIcon(new ImageIcon(getClass().getResource("/ti/images/phineasandferbsiyahlogo.png")));
        jLabel19.setIcon(new ImageIcon(getClass().getResource("/ti/images/gravityfallssiyahlogo.png")));
        jLabel21.setIcon(new ImageIcon(getClass().getResource("/ti/images/owlhouselogosiyah.png")));

        jLabel1.setText("Phineas and Ferb");
        jLabel3.setText("Gravity Falls");
        jLabel4.setText("The Owl House");
       
    
    }

    private void showPixarImages() {
        jLabel20.setIcon(new ImageIcon(getClass().getResource("/ti/images/carslogosiyah.png")));
        jLabel19.setIcon(new ImageIcon(getClass().getResource("/ti/images/insideoutsiyah.png")));
        jLabel21.setIcon(new ImageIcon(getClass().getResource("/ti/images/toystorysiyahlogo.png")));

        jLabel1.setText("Cars");
        jLabel3.setText("Inside Out");
        jLabel4.setText("Toy Story");

    }
    
        
    private void showAdventureTime(){
        jLabel32.setIcon(new ImageIcon(getClass().getResource("/ti/images/adventuretimebubblegumcard.png")));
        jLabel37.setIcon(new ImageIcon(getClass().getResource("/ti/images/adventuretimefinnandjakecard.png")));
        jLabel42.setIcon(new ImageIcon(getClass().getResource("/ti/images/adventuretimemarcelinecard.png")));
        
        jLabel10.setText("Bubble Gum");
        jLabel36.setText("Finn And Jack");
        jLabel41.setText("Marceline");
        
                value34 = 300; 
                value39 = 250;
                value44 = 220;
                updateLabelValues();
    }
    
    private void showCars(){
        jLabel32.setIcon(new ImageIcon(getClass().getResource("/ti/images/carsmcqueencard.png")));
        jLabel37.setIcon(new ImageIcon(getClass().getResource("/ti/images/carsmatercard.png")));
        jLabel42.setIcon(new ImageIcon(getClass().getResource("/ti/images/carssallycard.png")));
        
        jLabel10.setText("McQueen");
        jLabel36.setText("Mater");
        jLabel41.setText("Sally");
        
                value34 = 300;
                value39 = 200;
                value44 = 250;
                updateLabelValues();
    }
    
    private void showGravityFalls(){
        jLabel32.setIcon(new ImageIcon(getClass().getResource("/ti/images/gravityfallsdipercard.png")));
        jLabel37.setIcon(new ImageIcon(getClass().getResource("/ti/images/gravityfallsmabelcard.png")));
        jLabel42.setIcon(new ImageIcon(getClass().getResource("/ti/images/gravityfallsgideoncard.png")));
        
        jLabel10.setText("Dipper");
        jLabel36.setText("Mabel");
        jLabel41.setText("Gideon");
        
                value34 = 300; 
                value39 = 300;
                value44 = 170;
                updateLabelValues();
    }
    
    private void showInsideOut(){
        jLabel32.setIcon(new ImageIcon(getClass().getResource("/ti/images/insideoutjoycard.png")));
        jLabel37.setIcon(new ImageIcon(getClass().getResource("/ti/images/insideoutsadnesscard.png")));
        jLabel42.setIcon(new ImageIcon(getClass().getResource("/ti/images/insideoutallcard.png")));
        
        jLabel10.setText("Joy");
        jLabel36.setText("Sadness");
        jLabel41.setText("All");
        
                value34 = 300; 
                value39 = 250;
                value44 = 270;
                updateLabelValues();
    }
    
    private void showKimPossible(){
        jLabel32.setIcon(new ImageIcon(getClass().getResource("/ti/images/kimpossiblekpcard.png")));
        jLabel37.setIcon(new ImageIcon(getClass().getResource("/ti/images/kimpossibleroncard.png")));
        jLabel42.setIcon(new ImageIcon(getClass().getResource("/ti/images/kimpossibledrakkencard.png")));
        
        jLabel10.setText("Kim Possible");
        jLabel36.setText("Rone");
        jLabel41.setText("Drakken");
        
                value34 = 300; 
                value39 = 270;
                value44 = 200;
                updateLabelValues();
    }
    
    private void showOwlHouse(){
        jLabel32.setIcon(new ImageIcon(getClass().getResource("/ti/images/owlhousehunterwillowcard.png")));
        jLabel37.setIcon(new ImageIcon(getClass().getResource("/ti/images/owlhouselumitycard.png")));
        jLabel42.setIcon(new ImageIcon(getClass().getResource("/ti/images/owlhouseedacard.png")));
        
        jLabel10.setText("Hunter Will");
        jLabel36.setText("Lumity");
        jLabel41.setText("Eda");
        
                value34 = 300; 
                value39 = 250;
                value44 = 270;
                updateLabelValues();
    }

    
    private void showPandF(){
        jLabel32.setIcon(new ImageIcon(getClass().getResource("/ti/images/pfphineascard.png")));
        jLabel37.setIcon(new ImageIcon(getClass().getResource("/ti/images/pfferbcard.png")));
        jLabel42.setIcon(new ImageIcon(getClass().getResource("/ti/images/pfcandacecard.png")));
        
        jLabel10.setText("Phineas");
        jLabel36.setText("Ferb");
        jLabel41.setText("Candace");
        
                value34 = 300; 
                value39 = 270;
                value44 = 250;
                updateLabelValues();
    }
    
    private void showRegularShow(){
        jLabel32.setIcon(new ImageIcon(getClass().getResource("/ti/images/regularshowmorderigbycard.png")));
        jLabel37.setIcon(new ImageIcon(getClass().getResource("/ti/images/regularshowmorderigby2.png")));
        jLabel42.setIcon(new ImageIcon(getClass().getResource("/ti/images/regularshowbensoncard.png")));
        
        jLabel10.setText("Mordecai ve Rigby");
        jLabel36.setText("Mordecai ve Rigby");
        jLabel41.setText("Benson");
        
                value34 = 300; 
                value39 = 270;
                value44 = 250;
                updateLabelValues();
    }
    
        
    private void showToyStory(){
        jLabel32.setIcon(new ImageIcon(getClass().getResource("/ti/images/toystorywoodycard.png")));
        jLabel37.setIcon(new ImageIcon(getClass().getResource("/ti/images/toystorybuzzlightyearcard.png")));
        jLabel42.setIcon(new ImageIcon(getClass().getResource("/ti/images/toystoryaliencard.png")));
        
            jLabel10.setText("Woody");
            jLabel36.setText("Buzz");
            jLabel41.setText("Alien");
        
                value34 = 300; 
                value39 = 250;
                value44 = 250;
                updateLabelValues();
    }
    
    private void updateLabelValues() {
        jLabel34.setText(String.valueOf(value34));
        jLabel39.setText(String.valueOf(value39));
        jLabel44.setText(String.valueOf(value44));
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelShadow17 = new ti.swing.PanelShadow();
        gaugeChart15 = new ti.chart.GaugeChart();
        jLabel13 = new javax.swing.JLabel();
        panelShadow18 = new ti.swing.PanelShadow();
        gaugeChart16 = new ti.chart.GaugeChart();
        jLabel14 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        panelShadow4 = new ti.swing.PanelShadow();
        panelShadow1 = new ti.swing.PanelShadow();
        jLabel1 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        panelShadow7 = new ti.swing.PanelShadow();
        jLabel3 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        panelShadow8 = new ti.swing.PanelShadow();
        jLabel4 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        panelShadow5 = new ti.swing.PanelShadow();
        panelShadow14 = new ti.swing.PanelShadow();
        jLabel10 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        panelShadow23 = new ti.swing.PanelShadow();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        panelShadow24 = new ti.swing.PanelShadow();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        panelShadow22 = new ti.swing.PanelShadow();
        jLabel18 = new javax.swing.JLabel();
        panelShadow25 = new ti.swing.PanelShadow();
        jLabel22 = new javax.swing.JLabel();
        panelShadow30 = new ti.swing.PanelShadow();
        jLabel29 = new javax.swing.JLabel();
        panelShadow31 = new ti.swing.PanelShadow();
        jLabel30 = new javax.swing.JLabel();
        panelShadow26 = new ti.swing.PanelShadow();
        jLabel23 = new javax.swing.JLabel();
        panelShadow27 = new ti.swing.PanelShadow();
        jLabel24 = new javax.swing.JLabel();
        panelShadow29 = new ti.swing.PanelShadow();
        jLabel28 = new javax.swing.JLabel();
        panelShadow32 = new ti.swing.PanelShadow();
        jLabel31 = new javax.swing.JLabel();
        panelShadow34 = new ti.swing.PanelShadow();
        jLabel47 = new javax.swing.JLabel();
        panelShadow36 = new ti.swing.PanelShadow();
        jLabel49 = new javax.swing.JLabel();
        panelShadow37 = new ti.swing.PanelShadow();
        jLabel50 = new javax.swing.JLabel();
        panelShadow38 = new ti.swing.PanelShadow();
        jLabel51 = new javax.swing.JLabel();
        panelShadow39 = new ti.swing.PanelShadow();
        jLabel52 = new javax.swing.JLabel();

        panelShadow17.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        gaugeChart15.setColor1(new java.awt.Color(255, 255, 255));
        gaugeChart15.setColor2(new java.awt.Color(69, 71, 252));
        gaugeChart15.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N

        jLabel13.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(97, 97, 97));
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel13.setText("Total Income");

        panelShadow18.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        gaugeChart16.setColor1(new java.awt.Color(255, 255, 255));
        gaugeChart16.setColor2(new java.awt.Color(69, 71, 252));
        gaugeChart16.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N

        jLabel14.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(97, 97, 97));
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setText("Total Income");

        javax.swing.GroupLayout panelShadow18Layout = new javax.swing.GroupLayout(panelShadow18);
        panelShadow18.setLayout(panelShadow18Layout);
        panelShadow18Layout.setHorizontalGroup(
            panelShadow18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(gaugeChart16, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
            .addGroup(panelShadow18Layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelShadow18Layout.setVerticalGroup(
            panelShadow18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow18Layout.createSequentialGroup()
                .addComponent(jLabel14)
                .addGap(18, 18, 18)
                .addComponent(gaugeChart16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout panelShadow17Layout = new javax.swing.GroupLayout(panelShadow17);
        panelShadow17.setLayout(panelShadow17Layout);
        panelShadow17Layout.setHorizontalGroup(
            panelShadow17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(gaugeChart15, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
            .addGroup(panelShadow17Layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(panelShadow17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelShadow17Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(panelShadow18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        panelShadow17Layout.setVerticalGroup(
            panelShadow17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow17Layout.createSequentialGroup()
                .addComponent(jLabel13)
                .addGap(18, 18, 18)
                .addComponent(gaugeChart15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(panelShadow17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelShadow17Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(panelShadow18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addContainerGap()))
        );

        jLabel25.setText("jLabel25");

        jLabel26.setText("jLabel26");

        setBackground(new java.awt.Color(255, 255, 255));

        panelShadow4.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panelShadow1.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        jLabel1.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(97, 97, 97));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Adventure Time");

        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ti/images/adventuretimelogosiyah.png"))); // NOI18N
        jLabel20.setText("jLabel20");

        javax.swing.GroupLayout panelShadow1Layout = new javax.swing.GroupLayout(panelShadow1);
        panelShadow1.setLayout(panelShadow1Layout);
        panelShadow1Layout.setHorizontalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel20, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45))
        );
        panelShadow1Layout.setVerticalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow1Layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(0, 0, 0)
                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        panelShadow7.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        jLabel3.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(97, 97, 97));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Cars");

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ti/images/carslogosiyah.png"))); // NOI18N
        jLabel19.setText("jLabel19");

        javax.swing.GroupLayout panelShadow7Layout = new javax.swing.GroupLayout(panelShadow7);
        panelShadow7.setLayout(panelShadow7Layout);
        panelShadow7Layout.setHorizontalGroup(
            panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow7Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow7Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59))
        );
        panelShadow7Layout.setVerticalGroup(
            panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow7Layout.createSequentialGroup()
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jLabel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelShadow8.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        jLabel4.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(97, 97, 97));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Gravity Falls");

        jLabel21.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ti/images/gravityfallssiyahlogo.png"))); // NOI18N
        jLabel21.setText("jLabel21");

        javax.swing.GroupLayout panelShadow8Layout = new javax.swing.GroupLayout(panelShadow8);
        panelShadow8.setLayout(panelShadow8Layout);
        panelShadow8Layout.setHorizontalGroup(
            panelShadow8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow8Layout.createSequentialGroup()
                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow8Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32))
        );
        panelShadow8Layout.setVerticalGroup(
            panelShadow8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow8Layout.createSequentialGroup()
                .addComponent(jLabel4)
                .addGap(0, 0, 0)
                .addComponent(jLabel21, javax.swing.GroupLayout.DEFAULT_SIZE, 236, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelShadow4Layout = new javax.swing.GroupLayout(panelShadow4);
        panelShadow4.setLayout(panelShadow4Layout);
        panelShadow4Layout.setHorizontalGroup(
            panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow4Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(panelShadow1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(panelShadow7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(panelShadow8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(366, Short.MAX_VALUE))
        );
        panelShadow4Layout.setVerticalGroup(
            panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelShadow1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(88, 88, 88))
        );

        panelShadow5.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panelShadow14.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        jLabel10.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(97, 97, 97));
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("Princess Bubblegum");

        jLabel32.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ti/images/adventuretimebubblegumcard.png"))); // NOI18N

        jLabel33.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ti/images/coin.png"))); // NOI18N
        jLabel33.setText("jLabel33");

        jLabel34.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel34.setText("200");

        jLabel35.setFont(new java.awt.Font("Segoe UI", 2, 18)); // NOI18N
        jLabel35.setText("kredi");

        javax.swing.GroupLayout panelShadow14Layout = new javax.swing.GroupLayout(panelShadow14);
        panelShadow14.setLayout(panelShadow14Layout);
        panelShadow14Layout.setHorizontalGroup(
            panelShadow14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow14Layout.createSequentialGroup()
                .addComponent(jLabel32)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(panelShadow14Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelShadow14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow14Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel33, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelShadow14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelShadow14Layout.createSequentialGroup()
                                .addComponent(jLabel34, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(48, 48, 48))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow14Layout.createSequentialGroup()
                                .addComponent(jLabel35, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(14, 14, 14))))
                    .addGroup(panelShadow14Layout.createSequentialGroup()
                        .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        panelShadow14Layout.setVerticalGroup(
            panelShadow14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow14Layout.createSequentialGroup()
                .addComponent(jLabel10)
                .addGap(0, 0, 0)
                .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow14Layout.createSequentialGroup()
                        .addComponent(jLabel34, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jLabel35, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel33, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );

        panelShadow23.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        jLabel36.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(97, 97, 97));
        jLabel36.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel36.setText("Finn & Jake");

        jLabel37.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ti/images/adventuretimefinnandjakecard.png"))); // NOI18N

        jLabel38.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ti/images/coin.png"))); // NOI18N
        jLabel38.setText("jLabel33");

        jLabel39.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel39.setText("300");

        jLabel40.setFont(new java.awt.Font("Segoe UI", 2, 18)); // NOI18N
        jLabel40.setText("kredi");

        javax.swing.GroupLayout panelShadow23Layout = new javax.swing.GroupLayout(panelShadow23);
        panelShadow23.setLayout(panelShadow23Layout);
        panelShadow23Layout.setHorizontalGroup(
            panelShadow23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow23Layout.createSequentialGroup()
                .addComponent(jLabel37)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(panelShadow23Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelShadow23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow23Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel38, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelShadow23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelShadow23Layout.createSequentialGroup()
                                .addComponent(jLabel39, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(48, 48, 48))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow23Layout.createSequentialGroup()
                                .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(14, 14, 14))))
                    .addGroup(panelShadow23Layout.createSequentialGroup()
                        .addComponent(jLabel36, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        panelShadow23Layout.setVerticalGroup(
            panelShadow23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow23Layout.createSequentialGroup()
                .addComponent(jLabel36)
                .addGap(0, 0, 0)
                .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow23Layout.createSequentialGroup()
                        .addComponent(jLabel39, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel38, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );

        panelShadow24.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        jLabel41.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel41.setForeground(new java.awt.Color(97, 97, 97));
        jLabel41.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel41.setText("Marceline");

        jLabel42.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ti/images/adventuretimemarcelinecard.png"))); // NOI18N

        jLabel43.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ti/images/coin.png"))); // NOI18N
        jLabel43.setText("jLabel33");

        jLabel44.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel44.setText("150");

        jLabel45.setFont(new java.awt.Font("Segoe UI", 2, 18)); // NOI18N
        jLabel45.setText("kredi");

        javax.swing.GroupLayout panelShadow24Layout = new javax.swing.GroupLayout(panelShadow24);
        panelShadow24.setLayout(panelShadow24Layout);
        panelShadow24Layout.setHorizontalGroup(
            panelShadow24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow24Layout.createSequentialGroup()
                .addComponent(jLabel42)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(panelShadow24Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel43, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow24Layout.createSequentialGroup()
                        .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(48, 48, 48))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow24Layout.createSequentialGroup()
                        .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14, 14, 14))))
            .addGroup(panelShadow24Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel41, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelShadow24Layout.setVerticalGroup(
            panelShadow24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow24Layout.createSequentialGroup()
                .addComponent(jLabel41)
                .addGap(0, 0, 0)
                .addComponent(jLabel42, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow24Layout.createSequentialGroup()
                        .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel43, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );

        javax.swing.GroupLayout panelShadow5Layout = new javax.swing.GroupLayout(panelShadow5);
        panelShadow5.setLayout(panelShadow5Layout);
        panelShadow5Layout.setHorizontalGroup(
            panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow5Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(panelShadow14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addComponent(panelShadow23, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addComponent(panelShadow24, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );
        panelShadow5Layout.setVerticalGroup(
            panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow5Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelShadow23, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow24, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        panelShadow22.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        jLabel18.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(97, 97, 97));
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setText("Tümünü Görüntüle");

        javax.swing.GroupLayout panelShadow22Layout = new javax.swing.GroupLayout(panelShadow22);
        panelShadow22.setLayout(panelShadow22Layout);
        panelShadow22Layout.setHorizontalGroup(
            panelShadow22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow22Layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(64, Short.MAX_VALUE))
        );
        panelShadow22Layout.setVerticalGroup(
            panelShadow22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel18)
        );

        panelShadow25.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelShadow25.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelShadow25MouseClicked(evt);
            }
        });

        jLabel22.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(97, 97, 97));
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setText("Disney Channel");

        javax.swing.GroupLayout panelShadow25Layout = new javax.swing.GroupLayout(panelShadow25);
        panelShadow25.setLayout(panelShadow25Layout);
        panelShadow25Layout.setHorizontalGroup(
            panelShadow25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow25Layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addComponent(jLabel22)
                .addContainerGap(60, Short.MAX_VALUE))
        );
        panelShadow25Layout.setVerticalGroup(
            panelShadow25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel22)
        );

        panelShadow30.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelShadow30.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelShadow30MouseClicked(evt);
            }
        });

        jLabel29.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(97, 97, 97));
        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel29.setText("Cartoon Network");

        javax.swing.GroupLayout panelShadow30Layout = new javax.swing.GroupLayout(panelShadow30);
        panelShadow30.setLayout(panelShadow30Layout);
        panelShadow30Layout.setHorizontalGroup(
            panelShadow30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow30Layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addComponent(jLabel29)
                .addContainerGap(49, Short.MAX_VALUE))
        );
        panelShadow30Layout.setVerticalGroup(
            panelShadow30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel29)
        );

        panelShadow31.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelShadow31.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelShadow31MouseClicked(evt);
            }
        });

        jLabel30.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(97, 97, 97));
        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel30.setText("Pixar");

        javax.swing.GroupLayout panelShadow31Layout = new javax.swing.GroupLayout(panelShadow31);
        panelShadow31.setLayout(panelShadow31Layout);
        panelShadow31Layout.setHorizontalGroup(
            panelShadow31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow31Layout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addComponent(jLabel30)
                .addContainerGap(115, Short.MAX_VALUE))
        );
        panelShadow31Layout.setVerticalGroup(
            panelShadow31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel30)
        );

        panelShadow26.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelShadow26.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelShadow26MouseClicked(evt);
            }
        });

        jLabel23.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(97, 97, 97));
        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel23.setText("Adventure Time");

        javax.swing.GroupLayout panelShadow26Layout = new javax.swing.GroupLayout(panelShadow26);
        panelShadow26.setLayout(panelShadow26Layout);
        panelShadow26Layout.setHorizontalGroup(
            panelShadow26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow26Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel23))
        );
        panelShadow26Layout.setVerticalGroup(
            panelShadow26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel23)
        );

        panelShadow27.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelShadow27.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelShadow27MouseClicked(evt);
            }
        });

        jLabel24.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(97, 97, 97));
        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel24.setText("Gravity Falls");

        javax.swing.GroupLayout panelShadow27Layout = new javax.swing.GroupLayout(panelShadow27);
        panelShadow27.setLayout(panelShadow27Layout);
        panelShadow27Layout.setHorizontalGroup(
            panelShadow27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow27Layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addComponent(jLabel24)
                .addContainerGap())
        );
        panelShadow27Layout.setVerticalGroup(
            panelShadow27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel24, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        panelShadow29.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelShadow29.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelShadow29MouseClicked(evt);
            }
        });

        jLabel28.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(97, 97, 97));
        jLabel28.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel28.setText("Inside Out");

        javax.swing.GroupLayout panelShadow29Layout = new javax.swing.GroupLayout(panelShadow29);
        panelShadow29.setLayout(panelShadow29Layout);
        panelShadow29Layout.setHorizontalGroup(
            panelShadow29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow29Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel28)
                .addContainerGap(22, Short.MAX_VALUE))
        );
        panelShadow29Layout.setVerticalGroup(
            panelShadow29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel28, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        panelShadow32.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelShadow32.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelShadow32MouseClicked(evt);
            }
        });

        jLabel31.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(97, 97, 97));
        jLabel31.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel31.setText("Kim Possible");

        javax.swing.GroupLayout panelShadow32Layout = new javax.swing.GroupLayout(panelShadow32);
        panelShadow32.setLayout(panelShadow32Layout);
        panelShadow32Layout.setHorizontalGroup(
            panelShadow32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow32Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel31)
                .addContainerGap(13, Short.MAX_VALUE))
        );
        panelShadow32Layout.setVerticalGroup(
            panelShadow32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel31, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        panelShadow34.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelShadow34.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelShadow34MouseClicked(evt);
            }
        });

        jLabel47.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel47.setForeground(new java.awt.Color(97, 97, 97));
        jLabel47.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel47.setText("Owl House");

        javax.swing.GroupLayout panelShadow34Layout = new javax.swing.GroupLayout(panelShadow34);
        panelShadow34.setLayout(panelShadow34Layout);
        panelShadow34Layout.setHorizontalGroup(
            panelShadow34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow34Layout.createSequentialGroup()
                .addContainerGap(28, Short.MAX_VALUE)
                .addComponent(jLabel47)
                .addGap(22, 22, 22))
        );
        panelShadow34Layout.setVerticalGroup(
            panelShadow34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel47, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        panelShadow36.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelShadow36.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelShadow36MouseClicked(evt);
            }
        });

        jLabel49.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel49.setForeground(new java.awt.Color(97, 97, 97));
        jLabel49.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel49.setText("Cars");

        javax.swing.GroupLayout panelShadow36Layout = new javax.swing.GroupLayout(panelShadow36);
        panelShadow36.setLayout(panelShadow36Layout);
        panelShadow36Layout.setHorizontalGroup(
            panelShadow36Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow36Layout.createSequentialGroup()
                .addContainerGap(47, Short.MAX_VALUE)
                .addComponent(jLabel49)
                .addGap(46, 46, 46))
        );
        panelShadow36Layout.setVerticalGroup(
            panelShadow36Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel49, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        panelShadow37.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelShadow37.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelShadow37MouseClicked(evt);
            }
        });

        jLabel50.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel50.setForeground(new java.awt.Color(97, 97, 97));
        jLabel50.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel50.setText("Phineas&Ferb");

        javax.swing.GroupLayout panelShadow37Layout = new javax.swing.GroupLayout(panelShadow37);
        panelShadow37.setLayout(panelShadow37Layout);
        panelShadow37Layout.setHorizontalGroup(
            panelShadow37Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow37Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel50)
                .addGap(20, 20, 20))
        );
        panelShadow37Layout.setVerticalGroup(
            panelShadow37Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel50, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        panelShadow38.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelShadow38.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelShadow38MouseClicked(evt);
            }
        });

        jLabel51.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel51.setForeground(new java.awt.Color(97, 97, 97));
        jLabel51.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel51.setText("Toy Story");

        javax.swing.GroupLayout panelShadow38Layout = new javax.swing.GroupLayout(panelShadow38);
        panelShadow38.setLayout(panelShadow38Layout);
        panelShadow38Layout.setHorizontalGroup(
            panelShadow38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow38Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabel51)
                .addContainerGap(27, Short.MAX_VALUE))
        );
        panelShadow38Layout.setVerticalGroup(
            panelShadow38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel51, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        panelShadow39.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelShadow39.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelShadow39MouseClicked(evt);
            }
        });

        jLabel52.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel52.setForeground(new java.awt.Color(97, 97, 97));
        jLabel52.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel52.setText("Regular Show");

        javax.swing.GroupLayout panelShadow39Layout = new javax.swing.GroupLayout(panelShadow39);
        panelShadow39.setLayout(panelShadow39Layout);
        panelShadow39Layout.setHorizontalGroup(
            panelShadow39Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow39Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel52)
                .addGap(20, 20, 20))
        );
        panelShadow39Layout.setVerticalGroup(
            panelShadow39Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel52, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(panelShadow5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addComponent(panelShadow34, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addComponent(panelShadow37, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addComponent(panelShadow39, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addComponent(panelShadow38, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(384, 384, 384)
                        .addComponent(panelShadow22, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addComponent(panelShadow25, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(42, 42, 42)
                        .addComponent(panelShadow30, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(42, 42, 42)
                        .addComponent(panelShadow31, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(panelShadow26, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(29, 29, 29)
                                .addComponent(panelShadow36, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(29, 29, 29)
                                .addComponent(panelShadow27, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(29, 29, 29)
                                .addComponent(panelShadow29, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(29, 29, 29)
                                .addComponent(panelShadow32, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(panelShadow4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(259, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(38, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelShadow25, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow30, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow31, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(panelShadow4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelShadow26, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow27, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow29, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow32, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow36, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelShadow34, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow37, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow39, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow38, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(58, 58, 58)
                .addComponent(panelShadow5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(panelShadow22, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void panelShadow25MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelShadow25MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_panelShadow25MouseClicked

    private void panelShadow30MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelShadow30MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_panelShadow30MouseClicked

    private void panelShadow31MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelShadow31MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_panelShadow31MouseClicked

    private void panelShadow26MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelShadow26MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_panelShadow26MouseClicked

    private void panelShadow27MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelShadow27MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_panelShadow27MouseClicked

    private void panelShadow29MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelShadow29MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_panelShadow29MouseClicked

    private void panelShadow32MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelShadow32MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_panelShadow32MouseClicked

    private void panelShadow34MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelShadow34MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_panelShadow34MouseClicked

    private void panelShadow36MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelShadow36MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_panelShadow36MouseClicked

    private void panelShadow37MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelShadow37MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_panelShadow37MouseClicked

    private void panelShadow38MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelShadow38MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_panelShadow38MouseClicked

    private void panelShadow39MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelShadow39MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_panelShadow39MouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private ti.chart.GaugeChart gaugeChart15;
    private ti.chart.GaugeChart gaugeChart16;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private ti.swing.PanelShadow panelShadow1;
    private ti.swing.PanelShadow panelShadow14;
    private ti.swing.PanelShadow panelShadow17;
    private ti.swing.PanelShadow panelShadow18;
    private ti.swing.PanelShadow panelShadow22;
    private ti.swing.PanelShadow panelShadow23;
    private ti.swing.PanelShadow panelShadow24;
    private ti.swing.PanelShadow panelShadow25;
    private ti.swing.PanelShadow panelShadow26;
    private ti.swing.PanelShadow panelShadow27;
    private ti.swing.PanelShadow panelShadow29;
    private ti.swing.PanelShadow panelShadow30;
    private ti.swing.PanelShadow panelShadow31;
    private ti.swing.PanelShadow panelShadow32;
    private ti.swing.PanelShadow panelShadow34;
    private ti.swing.PanelShadow panelShadow36;
    private ti.swing.PanelShadow panelShadow37;
    private ti.swing.PanelShadow panelShadow38;
    private ti.swing.PanelShadow panelShadow39;
    private ti.swing.PanelShadow panelShadow4;
    private ti.swing.PanelShadow panelShadow5;
    private ti.swing.PanelShadow panelShadow7;
    private ti.swing.PanelShadow panelShadow8;
    // End of variables declaration//GEN-END:variables
}
