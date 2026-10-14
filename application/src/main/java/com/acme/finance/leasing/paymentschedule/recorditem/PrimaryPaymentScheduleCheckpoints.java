package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.HashMap;

public final class PrimaryPaymentScheduleCheckpoints {
    private PrimaryPaymentScheduleCheckpoints() {}

    /** Starts a primary payment schedule checkpoint in status idle. */
    public static PrimaryPaymentScheduleCheckpoint newPrimaryPaymentScheduleCheckpoint(String code, String name) {
        return new PrimaryPaymentScheduleCheckpoint(
                code,
                name,
                0,
                "",
                0,
                0,
                new HashMap<>(),
                0,
                0.0,
                0,
                0,
                PrimaryPaymentScheduleCheckpointStatus.IDLE);
    }
}
