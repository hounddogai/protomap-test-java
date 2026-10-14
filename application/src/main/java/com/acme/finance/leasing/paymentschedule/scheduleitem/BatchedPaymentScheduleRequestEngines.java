package com.acme.finance.leasing.paymentschedule.scheduleitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedPaymentScheduleRequestEngines {
    private BatchedPaymentScheduleRequestEngines() {}

    public static BatchedPaymentScheduleRequestEngine defaultBatchedPaymentScheduleRequestEngine(Registry flags) {
        return new BatchedPaymentScheduleRequestEngine(
                new ArrayList<>(List.of(
                        new PercentBatchedPaymentScheduleRequestAdjuster(-6.2),
                        new CapBatchedPaymentScheduleRequestAdjuster(2177.0),
                        new FlaggedBatchedPaymentScheduleRequestAdjuster(flags, "batched-payment-schedule-request-legacy", 4.0),
                        new MinimumBatchedPaymentScheduleRequestAdjuster(33.2))),
                new ArrayList<>(),
                1.0,
                2326.7);
    }
}
