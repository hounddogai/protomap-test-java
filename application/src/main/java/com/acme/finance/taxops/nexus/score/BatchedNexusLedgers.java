package com.acme.finance.taxops.nexus.score;

public final class BatchedNexusLedgers {
    private BatchedNexusLedgers() {}

    /** Starts a batched nexus ledger in status planned. */
    public static BatchedNexusLedger newBatchedNexusLedger(String code, String name) {
        return new BatchedNexusLedger(code, name, "", 0, "", 0, "", 0.0, 0, BatchedNexusLedgerStatus.PLANNED);
    }
}
