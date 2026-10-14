package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralScheduleEngines {
    private DeferralScheduleEngines() {}

    public static DeferralScheduleEngine defaultDeferralScheduleEngine() {
        return new DeferralScheduleEngine(
                new ArrayList<>(List.of(
                        new NameDeferralScheduleAdjuster(new HashMap<>(Map.of("east", 0.76, "retail", 0.83, "central", 1.0))),
                        new RoundingDeferralScheduleAdjuster(5.0),
                        new PercentDeferralScheduleAdjuster(3.1),
                        new TieredDeferralScheduleAdjuster(
                                new ArrayList<>(List.of(820.0, 6142.0, 8734.0, 9799.0)),
                                new ArrayList<>(List.of(1.02, 0.82, 0.89, 1.18))))),
                new ArrayList<>(),
                1.3,
                60038.5);
    }
}
