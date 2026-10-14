package com.acme.finance.leasing.amortization.summary;

public final class BatchedAmortizationSummaries {
    private BatchedAmortizationSummaries() {}

    /** Starts a batched amortization summary in status requested. */
    public static BatchedAmortizationSummary newBatchedAmortizationSummary(String code, String label) {
        return new BatchedAmortizationSummary(code, label, 0, 0, "", BatchedAmortizationSummaryStatus.REQUESTED);
    }
}
