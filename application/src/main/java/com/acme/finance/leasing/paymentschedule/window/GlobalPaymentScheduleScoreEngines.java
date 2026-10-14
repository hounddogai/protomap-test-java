package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalPaymentScheduleScoreEngines {
    private GlobalPaymentScheduleScoreEngines() {}

    public static GlobalPaymentScheduleScoreEngine defaultGlobalPaymentScheduleScoreEngine(Registry flags) {
        return new GlobalPaymentScheduleScoreEngine(
                new ArrayList<>(List.of(
                        new PercentGlobalPaymentScheduleScoreAdjuster(-3.0),
                        new RoundingGlobalPaymentScheduleScoreAdjuster(5.0),
                        new TieredGlobalPaymentScheduleScoreAdjuster(
                                new ArrayList<>(List.of(6984.0, 8237.0)),
                                new ArrayList<>(List.of(0.82, 1.15))),
                        new FlaggedGlobalPaymentScheduleScoreAdjuster(flags, "global-payment-schedule-score-strict", 8.5))),
                new ArrayList<>(),
                4.7,
                19754.4);
    }
}
