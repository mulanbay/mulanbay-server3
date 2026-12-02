package cn.mulanbay.pms.persistent.enums;

/**
 * 看病类型
 *
 * @author fenghong
 * @create 2017-07-10 21:44
 */
public enum TreatType {

    OUTPATIENT(0, "门诊"),
    MEDICINE_PURCHASE(1, "买药"),
    PHYSICAL_EXAM(2, "体检"),
    DENTAL(3, "看牙"),
    VACCINATION(4, "疫苗接种"),
    INPATIENT(5, "住院");

    private int value;

    private String name;

    TreatType(int value, String name) {
        this.value = value;
        this.name = name;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
