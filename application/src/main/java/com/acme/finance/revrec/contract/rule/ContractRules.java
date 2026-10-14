package com.acme.finance.revrec.contract.rule;

public final class ContractRules {
    private ContractRules() {}

    /** Starts a contract rule in status draft. */
    public static ContractRule newContractRule(String code, String title) {
        return new ContractRule(code, title, 0, "", 0.0, "", 0.0, 0, "", "", 0.0, ContractRuleStatus.DRAFT);
    }
}
