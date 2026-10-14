package com.acme.finance.revrec.contract.score;

public final class GlobalContractSummaries {
    private GlobalContractSummaries() {}

    /** Starts a global contract summary in status new. */
    public static GlobalContractSummary newGlobalContractSummary(String code, String label) {
        return new GlobalContractSummary(
                code,
                label,
                "",
                0,
                "",
                0,
                0.0,
                "",
                0.0,
                "",
                0.0,
                GlobalContractSummaryStatus.NEW);
    }
}
