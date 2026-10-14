package com.acme.finance.investor.distribution.review;

public final class DistributionLedgers {
    private DistributionLedgers() {}

    /** Starts a distribution ledger in status proposed. */
    public static DistributionLedger newDistributionLedger(String code, String label) {
        return new DistributionLedger(code, label, 0, false, "", "", 0, "", "", DistributionLedgerStatus.PROPOSED);
    }
}
