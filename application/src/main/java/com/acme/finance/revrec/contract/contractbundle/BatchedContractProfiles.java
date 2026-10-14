package com.acme.finance.revrec.contract.contractbundle;

public final class BatchedContractProfiles {
    private BatchedContractProfiles() {}

    /** Starts a batched contract profile in status idle. */
    public static BatchedContractProfile newBatchedContractProfile(String code, String name) {
        return new BatchedContractProfile(
                code,
                name,
                "",
                "",
                0.0,
                0.0,
                "",
                "",
                "",
                "",
                BatchedContractProfileStatus.IDLE);
    }
}
