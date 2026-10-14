package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalScheduleEngines {
    private RenewalScheduleEngines() {}

    public static RenewalScheduleEngine defaultRenewalScheduleEngine() {
        return new RenewalScheduleEngine(
                new ArrayList<>(List.of(
                        new PercentRenewalScheduleAdjuster(15.3),
                        new ChannelRenewalScheduleAdjuster(new HashMap<>(Map.of("central", 1.03))),
                        new RoundingRenewalScheduleAdjuster(0.1))),
                new ArrayList<>(),
                0.0,
                55743.8);
    }
}
