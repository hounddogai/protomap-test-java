package com.acme.finance.spendctl.receipt.batch;

public final class LenientReceiptVariances {
    private LenientReceiptVariances() {}

    /** Starts a lenient receipt variance in status open. */
    public static LenientReceiptVariance newLenientReceiptVariance(String code, String name) {
        return new LenientReceiptVariance(code, name, 0.0, "", false, LenientReceiptVarianceStatus.OPEN);
    }
}
