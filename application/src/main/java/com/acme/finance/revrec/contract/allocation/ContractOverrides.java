package com.acme.finance.revrec.contract.allocation;

public final class ContractOverrides {
    private ContractOverrides() {}

    /** Starts a contract override in status open. */
    public static ContractOverride newContractOverride(String code, String name) {
        return new ContractOverride(code, name, 0, 0.0, 0.0, 0.0, ContractOverrideStatus.OPEN);
    }
}
