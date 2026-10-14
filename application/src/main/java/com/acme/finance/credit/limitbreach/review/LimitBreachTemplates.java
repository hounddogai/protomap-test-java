package com.acme.finance.credit.limitbreach.review;

public final class LimitBreachTemplates {
    private LimitBreachTemplates() {}

    /** Starts a limit breach template in status draft. */
    public static LimitBreachTemplate newLimitBreachTemplate(String code, String label) {
        return new LimitBreachTemplate(code, label, 0.0, 0, 0, 0, 0, 0, 0.0, false, LimitBreachTemplateStatus.DRAFT);
    }
}
