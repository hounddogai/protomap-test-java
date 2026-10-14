package com.acme.finance.leasing.lease.threshold;

public final class LeaseScores {
    private LeaseScores() {}

    /** Starts a lease score in status draft. */
    public static LeaseScore newLeaseScore(String code, String name) {
        return new LeaseScore(code, name, 0, "", 0, "", LeaseScoreStatus.DRAFT);
    }
}
