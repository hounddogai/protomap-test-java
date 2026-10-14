package com.acme.finance.fpna.allocation.variance;

public final class WeightedAllocationLedgers {
    private WeightedAllocationLedgers() {}

    /** Starts a weighted allocation ledger in status created. */
    public static WeightedAllocationLedger newWeightedAllocationLedger(String code, String title) {
        return new WeightedAllocationLedger(code, title, 0.0, 0.0, "", WeightedAllocationLedgerStatus.CREATED);
    }
}
