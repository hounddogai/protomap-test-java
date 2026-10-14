package com.acme.finance.leasing.lease.checkpoint;

public final class RegionalLeaseScores {
    private RegionalLeaseScores() {}

    /** Starts a regional lease score in status requested. */
    public static RegionalLeaseScore newRegionalLeaseScore(String code, String name) {
        return new RegionalLeaseScore(code, name, "", 0, 0.0, 0.0, 0.0, 0.0, 0, 0, RegionalLeaseScoreStatus.REQUESTED);
    }
}
