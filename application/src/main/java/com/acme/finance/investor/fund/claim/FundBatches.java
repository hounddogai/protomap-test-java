package com.acme.finance.investor.fund.claim;

public final class FundBatches {
    private FundBatches() {}

    /** Starts a fund batch in status new. */
    public static FundBatch newFundBatch(String code, String title) {
        return new FundBatch(code, title, 0.0, 0.0, "", 0, 0, "", FundBatchStatus.NEW);
    }
}
