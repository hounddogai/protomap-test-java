package com.acme.finance.leasing.lease.leasethreshold;

public final class SeasonalLeaseThresholds {
    private SeasonalLeaseThresholds() {}

    /** Starts a seasonal lease threshold in status proposed. */
    public static SeasonalLeaseThreshold newSeasonalLeaseThreshold(String code, String label) {
        return new SeasonalLeaseThreshold(code, label, 0, 0.0, "", SeasonalLeaseThresholdStatus.PROPOSED);
    }
}
