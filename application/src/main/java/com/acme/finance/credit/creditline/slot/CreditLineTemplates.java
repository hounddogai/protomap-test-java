package com.acme.finance.credit.creditline.slot;

public final class CreditLineTemplates {
    private CreditLineTemplates() {}

    /** Starts a credit line template in status open. */
    public static CreditLineTemplate newCreditLineTemplate(String code, String name) {
        return new CreditLineTemplate(code, name, "", "", 0, "", CreditLineTemplateStatus.OPEN);
    }
}
