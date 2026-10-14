package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineTargetEngines {
    private CreditLineTargetEngines() {}

    public static CreditLineTargetEngine defaultCreditLineTargetEngine() {
        return new CreditLineTargetEngine(
                new ArrayList<>(List.of(
                        new PercentCreditLineTargetAdjuster(-6.2),
                        new ChannelCreditLineTargetAdjuster(new HashMap<>(Map.of("south", 0.82, "retail", 1.22))),
                        new CapCreditLineTargetAdjuster(37847.0),
                        new TieredCreditLineTargetAdjuster(
                                new ArrayList<>(List.of(8484.0, 8803.0)),
                                new ArrayList<>(List.of(0.88, 1.05))),
                        new RoundingCreditLineTargetAdjuster(0.5))),
                new ArrayList<>(),
                1.3,
                77235.5);
    }
}
