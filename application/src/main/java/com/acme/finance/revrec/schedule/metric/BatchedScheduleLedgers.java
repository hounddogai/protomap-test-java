package com.acme.finance.revrec.schedule.metric;

public final class BatchedScheduleLedgers {
    private BatchedScheduleLedgers() {}

    /** Starts a batched schedule ledger in status requested. */
    public static BatchedScheduleLedger newBatchedScheduleLedger(String code, String label) {
        return new BatchedScheduleLedger(code, label, false, "", 0, 0, BatchedScheduleLedgerStatus.REQUESTED);
    }
}
