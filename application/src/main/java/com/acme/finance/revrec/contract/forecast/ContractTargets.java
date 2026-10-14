package com.acme.finance.revrec.contract.forecast;

public final class ContractTargets {
    private ContractTargets() {}

    /** Starts a contract target in status proposed. */
    public static ContractTarget newContractTarget(String code, String label) {
        return new ContractTarget(code, label, 0, 0, 0.0, "", 0, 0, 0, 0.0, ContractTargetStatus.PROPOSED);
    }
}
