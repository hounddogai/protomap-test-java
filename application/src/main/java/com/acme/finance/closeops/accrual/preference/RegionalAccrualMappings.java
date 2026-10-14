package com.acme.finance.closeops.accrual.preference;

public final class RegionalAccrualMappings {
    private RegionalAccrualMappings() {}

    /** Starts a regional accrual mapping in status draft. */
    public static RegionalAccrualMapping newRegionalAccrualMapping(String code, String title) {
        return new RegionalAccrualMapping(
                code,
                title,
                0.0,
                0.0,
                "",
                "",
                "",
                "",
                0.0,
                false,
                "",
                RegionalAccrualMappingStatus.DRAFT);
    }
}
