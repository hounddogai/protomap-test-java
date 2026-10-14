package com.acme.finance.cashmgmt.cashposition.template;

public final class CashPositionTemplates {
    private CashPositionTemplates() {}

    /** Starts a cash position template in status open. */
    public static CashPositionTemplate newCashPositionTemplate(String code, String title) {
        return new CashPositionTemplate(code, title, "", "", false, 0, CashPositionTemplateStatus.OPEN);
    }
}
