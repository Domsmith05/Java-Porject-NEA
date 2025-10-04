/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package nealogin;

/**
 *
 * @author smith
 */
class ATimesheet {
    private int INTYEAR, INTPERIOD, INTWEEK, EMPLOYEEID, INTHOURSMON, INTHOURSTUE, INTHOURSWED, INTHOURSTHU, INTHOURSFRI;
    private Boolean TXTSUBMITTED, TXTAPPROVED;
    // password , String password
    public ATimesheet(int INTYEAR, int INTPERIOD, int INTWEEK, int EMPLOYEEID, int INTHOURSMON, int INTHOURSTUE, int INTHOURSWED, int INTHOURSTHU,
            int INTHOURSFRI, Boolean TXTSUBMITTED, Boolean TXTAPPROVED)
    {
        this.EMPLOYEEID=EMPLOYEEID;
        this.INTYEAR=INTYEAR;
        this.INTPERIOD=INTPERIOD;
        this.INTWEEK=INTWEEK;
        this.INTHOURSMON=INTHOURSMON;
        this.INTHOURSTUE=INTHOURSTUE;
        this.INTHOURSWED=INTHOURSWED;
        this.INTHOURSTHU=INTHOURSTHU;
        this.INTHOURSFRI=INTHOURSFRI;
        this.TXTSUBMITTED=TXTSUBMITTED;
        this.TXTAPPROVED=TXTAPPROVED;
      //  this.password=password;
    }
    public int getEMPLOYEEID(){
        return EMPLOYEEID;
    }
    public int getWeek() {
        return INTWEEK;
    }
    public int getINTHOURSMON(){
        return INTHOURSMON;
    }
    public int getINTHOURSTUE(){
        return INTHOURSTUE;
    }
    public int getINTHOURSWED(){
        return INTHOURSWED;
    }
    public int getINTHOURSTHU(){
        return INTHOURSTHU;
    }
    public int getINTHOURSFRI(){
        return INTHOURSFRI;
    }
    public Boolean getTXTAPPROVED(){
        return TXTAPPROVED;
    }
    public Boolean getTXTSUBMITTED(){
        return TXTSUBMITTED;
    }
}
