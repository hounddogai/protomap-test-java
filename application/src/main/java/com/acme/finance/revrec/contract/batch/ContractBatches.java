package com.acme.finance.revrec.contract.batch;

public final class ContractBatches {
    private ContractBatches() {}

    /** Starts a contract batch in status new. */
    public static ContractBatch newContractBatch(String code, String title) {
        return new ContractBatch(code, title, "", false, "", "", "", "", 0.0, false, 0.0, ContractBatchStatus.NEW);
    }
}
