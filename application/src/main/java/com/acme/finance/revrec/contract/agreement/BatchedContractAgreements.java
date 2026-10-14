package com.acme.finance.revrec.contract.agreement;

public final class BatchedContractAgreements {
    private BatchedContractAgreements() {}

    /** Starts a batched contract agreement in status proposed. */
    public static BatchedContractAgreement newBatchedContractAgreement(String code, String name) {
        return new BatchedContractAgreement(code, name, 0.0, 0.0, "", BatchedContractAgreementStatus.PROPOSED);
    }
}
