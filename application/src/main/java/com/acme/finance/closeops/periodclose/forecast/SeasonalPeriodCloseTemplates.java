package com.acme.finance.closeops.periodclose.forecast;

public final class SeasonalPeriodCloseTemplates {
    private SeasonalPeriodCloseTemplates() {}

    /** Starts a seasonal period close template in status proposed. */
    public static SeasonalPeriodCloseTemplate newSeasonalPeriodCloseTemplate(String code, String title) {
        return new SeasonalPeriodCloseTemplate(
                code,
                title,
                "",
                0.0,
                "",
                0.0,
                0,
                0,
                0.0,
                SeasonalPeriodCloseTemplateStatus.PROPOSED);
    }
}
