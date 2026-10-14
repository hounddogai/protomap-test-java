package com.acme.finance.revrec.contract.allocation;

public final class ContractScores {
    private ContractScores() {}

    /** Starts a contract score in status open. */
    public static ContractScore newContractScore(String code, String name) {
        return new ContractScore(code, name, 0.0, 0.0, 0.0, "", "", "", "", 0.0, 0.0, ContractScoreStatus.OPEN);
    }
}
