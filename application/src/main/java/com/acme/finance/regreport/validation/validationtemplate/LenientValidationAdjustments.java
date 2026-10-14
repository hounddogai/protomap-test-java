package com.acme.finance.regreport.validation.validationtemplate;

public final class LenientValidationAdjustments {
    private LenientValidationAdjustments() {}

    /** Starts a lenient validation adjustment in status idle. */
    public static LenientValidationAdjustment newLenientValidationAdjustment(String code, String name) {
        return new LenientValidationAdjustment(
                code,
                name,
                "",
                "",
                0,
                "",
                0.0,
                0.0,
                LenientValidationAdjustmentStatus.IDLE);
    }
}
