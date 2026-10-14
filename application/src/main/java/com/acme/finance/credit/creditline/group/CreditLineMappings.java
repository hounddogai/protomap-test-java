package com.acme.finance.credit.creditline.group;

public final class CreditLineMappings {
    private CreditLineMappings() {}

    /** Starts a credit line mapping in status created. */
    public static CreditLineMapping newCreditLineMapping(String code, String title) {
        return new CreditLineMapping(code, title, "", 0.0, 0, "", 0, CreditLineMappingStatus.CREATED);
    }
}
