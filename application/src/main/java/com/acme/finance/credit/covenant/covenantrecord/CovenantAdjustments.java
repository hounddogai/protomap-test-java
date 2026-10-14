package com.acme.finance.credit.covenant.covenantrecord;

public final class CovenantAdjustments {
    private CovenantAdjustments() {}

    /** Starts a covenant adjustment in status new. */
    public static CovenantAdjustment newCovenantAdjustment(String code, String name) {
        return new CovenantAdjustment(code, name, 0.0, 0, false, "", 0.0, 0, CovenantAdjustmentStatus.NEW);
    }
}
