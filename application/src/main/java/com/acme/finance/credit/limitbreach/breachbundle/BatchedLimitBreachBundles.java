package com.acme.finance.credit.limitbreach.breachbundle;

public final class BatchedLimitBreachBundles {
    private BatchedLimitBreachBundles() {}

    /** Starts a batched limit breach bundle in status idle. */
    public static BatchedLimitBreachBundle newBatchedLimitBreachBundle(String code, String name) {
        return new BatchedLimitBreachBundle(code, name, false, 0.0, "", "", 0.0, BatchedLimitBreachBundleStatus.IDLE);
    }
}
