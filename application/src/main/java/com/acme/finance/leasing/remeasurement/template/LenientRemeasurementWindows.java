package com.acme.finance.leasing.remeasurement.template;

public final class LenientRemeasurementWindows {
    private LenientRemeasurementWindows() {}

    /** Starts a lenient remeasurement window in status proposed. */
    public static LenientRemeasurementWindow newLenientRemeasurementWindow(String code, String name) {
        return new LenientRemeasurementWindow(code, name, 0, "", "", "", "", LenientRemeasurementWindowStatus.PROPOSED);
    }
}
