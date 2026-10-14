package com.acme.finance.revrec.contract.segment;

public final class ContractPolicies {
    private ContractPolicies() {}

    /** Starts a contract policy in status proposed. */
    public static ContractPolicy newContractPolicy(String code, String name) {
        return new ContractPolicy(code, name, "", "", false, 0.0, 0, "", "", "", false, ContractPolicyStatus.PROPOSED);
    }
}
