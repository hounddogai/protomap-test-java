package com.acme.finance.revrec.contract.rollup;

public final class ContractRollups {
    private ContractRollups() {}

    /** Starts a contract rollup in status draft. */
    public static ContractRollup newContractRollup(String code, String title) {
        return new ContractRollup(code, title, 0, 0, 0.0, ContractRollupStatus.DRAFT);
    }
}
