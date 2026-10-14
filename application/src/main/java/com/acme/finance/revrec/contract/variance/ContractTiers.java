package com.acme.finance.revrec.contract.variance;

public final class ContractTiers {
    private ContractTiers() {}

    /** Starts a contract tier in status created. */
    public static ContractTier newContractTier(String code, String label) {
        return new ContractTier(code, label, false, 0, 0.0, 0, ContractTierStatus.CREATED);
    }
}
