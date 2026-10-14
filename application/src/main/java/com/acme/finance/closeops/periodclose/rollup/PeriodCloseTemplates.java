package com.acme.finance.closeops.periodclose.rollup;

public final class PeriodCloseTemplates {
    private PeriodCloseTemplates() {}

    /** Starts a period close template in status open. */
    public static PeriodCloseTemplate newPeriodCloseTemplate(String code, String name) {
        return new PeriodCloseTemplate(code, name, 0, false, 0.0, PeriodCloseTemplateStatus.OPEN);
    }
}
