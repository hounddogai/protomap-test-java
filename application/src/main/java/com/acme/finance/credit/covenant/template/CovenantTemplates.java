package com.acme.finance.credit.covenant.template;

public final class CovenantTemplates {
    private CovenantTemplates() {}

    /** Starts a covenant template in status open. */
    public static CovenantTemplate newCovenantTemplate(String code, String label) {
        return new CovenantTemplate(code, label, false, "", false, false, 0, 0, "", CovenantTemplateStatus.OPEN);
    }
}
