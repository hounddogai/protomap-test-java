package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedPaymentScheduleBatchEngines {
    private BatchedPaymentScheduleBatchEngines() {}

    public static BatchedPaymentScheduleBatchEngine defaultBatchedPaymentScheduleBatchEngine(Registry flags) {
        return new BatchedPaymentScheduleBatchEngine(
                new ArrayList<>(List.of(
                        new BatchedPaymentScheduleBatchGraceDaysOffsetAdjuster(1.92),
                        new FlaggedBatchedPaymentScheduleBatchAdjuster(flags, "batched-payment-schedule-batch-global", 1.6),
                        new PercentBatchedPaymentScheduleBatchAdjuster(-5.1))),
                new ArrayList<>(),
                3.0,
                54868.8);
    }
}
