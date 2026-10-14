package com.acme.finance.revrec.contract.rollup;

public final class ContractSummaries {
    private ContractSummaries() {}

    /** Starts a contract summary in status draft. */
    public static ContractSummary newContractSummary(String code, String title) {
        return new ContractSummary(code, title, 0.0, "", 0, 0, ContractSummaryStatus.DRAFT);
    }
}
