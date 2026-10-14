package com.acme.finance.leasing.paymentschedule.proposal;

public final class BatchedPaymentScheduleBatches {
    private BatchedPaymentScheduleBatches() {}

    /** Starts a batched payment schedule batch in status new. */
    public static BatchedPaymentScheduleBatch newBatchedPaymentScheduleBatch(String code, String name) {
        return new BatchedPaymentScheduleBatch(
                code,
                name,
                0,
                0,
                0,
                false,
                0,
                0,
                0.0,
                "",
                BatchedPaymentScheduleBatchStatus.NEW);
    }
}
