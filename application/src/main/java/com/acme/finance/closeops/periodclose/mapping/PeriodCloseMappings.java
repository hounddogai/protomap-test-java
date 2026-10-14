package com.acme.finance.closeops.periodclose.mapping;

public final class PeriodCloseMappings {
    private PeriodCloseMappings() {}

    /** Starts a period close mapping in status draft. */
    public static PeriodCloseMapping newPeriodCloseMapping(String code, String name) {
        return new PeriodCloseMapping(code, name, 0.0, 0.0, 0.0, 0, 0, 0.0, 0.0, PeriodCloseMappingStatus.DRAFT);
    }
}
