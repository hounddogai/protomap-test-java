package com.acme.finance.cashmgmt.cashposition.positiontemplate;

public final class SeasonalCashPositionTemplates {
    private SeasonalCashPositionTemplates() {}

    /** Starts a seasonal cash position template in status proposed. */
    public static SeasonalCashPositionTemplate newSeasonalCashPositionTemplate(String code, String label) {
        return new SeasonalCashPositionTemplate(
                code,
                label,
                0,
                "",
                "",
                0,
                0,
                SeasonalCashPositionTemplateStatus.PROPOSED);
    }
}
