package com.acme.finance.taxops.provision.provisionpreference;

public final class SeasonalProvisionAdjustments {
    private SeasonalProvisionAdjustments() {}

    /** Starts a seasonal provision adjustment in status open. */
    public static SeasonalProvisionAdjustment newSeasonalProvisionAdjustment(String code, String title) {
        return new SeasonalProvisionAdjustment(
                code,
                title,
                0,
                0,
                "",
                "",
                "",
                false,
                0,
                0.0,
                0,
                SeasonalProvisionAdjustmentStatus.OPEN);
    }
}
