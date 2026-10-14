package com.acme.finance.revrec.contract.baseline;

public final class ContractBaselines {
    private ContractBaselines() {}

    /** Starts a contract baseline in status created. */
    public static ContractBaseline newContractBaseline(String code, String title) {
        return new ContractBaseline(code, title, "", 0, 0, 0, 0.0, "", "", ContractBaselineStatus.CREATED);
    }
}
