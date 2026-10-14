package com.acme.finance.closeops.elimination.segment;

public final class EliminationTemplates {
    private EliminationTemplates() {}

    /** Starts a elimination template in status proposed. */
    public static EliminationTemplate newEliminationTemplate(String code, String name) {
        return new EliminationTemplate(code, name, false, 0.0, "", EliminationTemplateStatus.PROPOSED);
    }
}
