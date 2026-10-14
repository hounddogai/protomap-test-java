package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public final class CappedPaymentScheduleSlotEngines {
    private CappedPaymentScheduleSlotEngines() {}

    public static CappedPaymentScheduleSlotEngine defaultCappedPaymentScheduleSlotEngine() {
        return new CappedPaymentScheduleSlotEngine(
                new ArrayList<>(List.of(
                        new CappedPaymentScheduleSlotInterestRateOffsetAdjuster(0.98),
                        new RoundingCappedPaymentScheduleSlotAdjuster(1.0),
                        new TieredCappedPaymentScheduleSlotAdjuster(
                                new ArrayList<>(List.of(2993.0, 7596.0, 7778.0)),
                                new ArrayList<>(List.of(0.82, 1.11, 0.96))),
                        new PercentCappedPaymentScheduleSlotAdjuster(-0.3))),
                new ArrayList<>(),
                1.3,
                73323.1);
    }
}
