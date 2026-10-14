package com.acme.finance.investor.fund.batch;

public final class LenientFundBatches {
    private LenientFundBatches() {}

    /** Starts a lenient fund batch in status new. */
    public static LenientFundBatch newLenientFundBatch(String code, String name) {
        return new LenientFundBatch(code, name, "", "", "", false, "", 0.0, LenientFundBatchStatus.NEW);
    }
}
