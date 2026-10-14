package com.acme.finance.revrec.contract.rule;

public final class ContractEstimates {
    private ContractEstimates() {}

    /** Starts a contract estimate in status new. */
    public static ContractEstimate newContractEstimate(String code, String name) {
        return new ContractEstimate(code, name, "", 0.0, 0.0, 0, "", ContractEstimateStatus.NEW);
    }
}
