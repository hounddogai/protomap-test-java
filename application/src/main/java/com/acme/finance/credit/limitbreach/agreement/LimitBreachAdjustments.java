package com.acme.finance.credit.limitbreach.agreement;

public final class LimitBreachAdjustments {
    private LimitBreachAdjustments() {}

    /** Starts a limit breach adjustment in status new. */
    public static LimitBreachAdjustment newLimitBreachAdjustment(String code, String label) {
        return new LimitBreachAdjustment(code, label, "", "", "", "", 0.0, LimitBreachAdjustmentStatus.NEW);
    }
}
