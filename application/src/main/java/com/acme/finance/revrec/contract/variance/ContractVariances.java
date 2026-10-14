package com.acme.finance.revrec.contract.variance;

public final class ContractVariances {
    private ContractVariances() {}

    /** Starts a contract variance in status idle. */
    public static ContractVariance newContractVariance(String code, String label) {
        return new ContractVariance(code, label, 0, 0, 0, 0, "", 0, "", false, ContractVarianceStatus.IDLE);
    }
}
