package com.acme.finance.credit.limitbreach.review;

public final class CappedLimitBreachTemplates {
    private CappedLimitBreachTemplates() {}

    /** Starts a capped limit breach template in status created. */
    public static CappedLimitBreachTemplate newCappedLimitBreachTemplate(String code, String label) {
        return new CappedLimitBreachTemplate(
                code,
                label,
                "",
                0.0,
                false,
                "",
                0,
                CappedLimitBreachTemplateStatus.CREATED);
    }
}
