package com.acme.finance.revrec.contract.contractbundle;

public final class BatchedContractBundles {
    private BatchedContractBundles() {}

    /** Starts a batched contract bundle in status idle. */
    public static BatchedContractBundle newBatchedContractBundle(String code, String name) {
        return new BatchedContractBundle(code, name, "", 0.0, 0.0, "", "", false, 0, BatchedContractBundleStatus.IDLE);
    }
}
