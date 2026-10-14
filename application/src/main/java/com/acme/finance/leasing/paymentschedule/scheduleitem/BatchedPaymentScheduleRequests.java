package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.HashMap;

public final class BatchedPaymentScheduleRequests {
    private BatchedPaymentScheduleRequests() {}

    /** Starts a batched payment schedule request in status requested. */
    public static BatchedPaymentScheduleRequest newBatchedPaymentScheduleRequest(String code, String label) {
        return new BatchedPaymentScheduleRequest(
                code,
                label,
                "",
                "",
                0,
                0,
                new HashMap<>(),
                "",
                0,
                "",
                0.0,
                BatchedPaymentScheduleRequestStatus.REQUESTED);
    }
}
