package com.acme.finance.taxops.taxreturn.draft;

public final class BatchedTaxReturnGroups {
    private BatchedTaxReturnGroups() {}

    /** Starts a batched tax return group in status requested. */
    public static BatchedTaxReturnGroup newBatchedTaxReturnGroup(String code, String label) {
        return new BatchedTaxReturnGroup(code, label, "", 0.0, "", BatchedTaxReturnGroupStatus.REQUESTED);
    }
}
