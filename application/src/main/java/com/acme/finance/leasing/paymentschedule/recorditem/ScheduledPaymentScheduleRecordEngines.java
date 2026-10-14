package com.acme.finance.leasing.paymentschedule.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledPaymentScheduleRecordEngines {
    private ScheduledPaymentScheduleRecordEngines() {}

    public static ScheduledPaymentScheduleRecordEngine defaultScheduledPaymentScheduleRecordEngine(Registry flags) {
        return new ScheduledPaymentScheduleRecordEngine(
                new ArrayList<>(List.of(
                        new MinimumScheduledPaymentScheduleRecordAdjuster(10.3),
                        new RoundingScheduledPaymentScheduleRecordAdjuster(0.05),
                        new PercentScheduledPaymentScheduleRecordAdjuster(18.8),
                        new FlaggedScheduledPaymentScheduleRecordAdjuster(
                                flags,
                                "scheduled-payment-schedule-record-regional",
                                3.7),
                        new ScheduledPaymentScheduleRecordRetriesOffsetAdjuster(0.07))),
                new ArrayList<>(),
                2.7,
                71685.0);
    }
}
