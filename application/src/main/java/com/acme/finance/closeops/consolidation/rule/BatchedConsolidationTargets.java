package com.acme.finance.closeops.consolidation.rule;

public final class BatchedConsolidationTargets {
    private BatchedConsolidationTargets() {}

    /** Starts a batched consolidation target in status requested. */
    public static BatchedConsolidationTarget newBatchedConsolidationTarget(String code, String title) {
        return new BatchedConsolidationTarget(code, title, 0, 0, 0.0, 0.0, BatchedConsolidationTargetStatus.REQUESTED);
    }
}
