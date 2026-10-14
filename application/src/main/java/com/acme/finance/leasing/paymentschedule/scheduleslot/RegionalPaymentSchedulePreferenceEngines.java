package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalPaymentSchedulePreferenceEngines {
    private RegionalPaymentSchedulePreferenceEngines() {}

    public static RegionalPaymentSchedulePreferenceEngine defaultRegionalPaymentSchedulePreferenceEngine(Registry flags) {
        return new RegionalPaymentSchedulePreferenceEngine(
                new ArrayList<>(List.of(
                        new PercentRegionalPaymentSchedulePreferenceAdjuster(-21.2),
                        new LocaleRegionalPaymentSchedulePreferenceAdjuster(
                                new HashMap<>(Map.of("north", 1.22, "central", 0.95, "east", 0.92))),
                        new CapRegionalPaymentSchedulePreferenceAdjuster(18950.0),
                        new FlaggedRegionalPaymentSchedulePreferenceAdjuster(
                                flags,
                                "regional-payment-schedule-preference-default",
                                8.5),
                        new RegionalPaymentSchedulePreferenceScoreOffsetAdjuster(0.4))),
                new ArrayList<>(),
                0.8,
                16161.8);
    }
}
