package com.acme.finance.investor.capitalcall.template;

public final class SeasonalCapitalCallTemplates {
    private SeasonalCapitalCallTemplates() {}

    /** Starts a seasonal capital call template in status open. */
    public static SeasonalCapitalCallTemplate newSeasonalCapitalCallTemplate(String code, String name) {
        return new SeasonalCapitalCallTemplate(
                code,
                name,
                "",
                0.0,
                0,
                0.0,
                "",
                false,
                SeasonalCapitalCallTemplateStatus.OPEN);
    }
}
