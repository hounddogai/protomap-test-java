package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.HashMap;

public final class PendingPaymentScheduleRequests {
    private PendingPaymentScheduleRequests() {}

    /** Starts a pending payment schedule request in status requested. */
    public static PendingPaymentScheduleRequest newPendingPaymentScheduleRequest(String code, String title) {
        return new PendingPaymentScheduleRequest(
                code,
                title,
                0.0,
                new HashMap<>(),
                "",
                PendingPaymentScheduleRequestStatus.REQUESTED);
    }
}
