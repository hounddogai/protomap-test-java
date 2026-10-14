package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallTierEngines {
    private CapitalCallTierEngines() {}

    public static CapitalCallTierEngine defaultCapitalCallTierEngine() {
        return new CapitalCallTierEngine(
                new ArrayList<>(List.of(
                        new RoundingCapitalCallTierAdjuster(0.05),
                        new TieredCapitalCallTierAdjuster(
                                new ArrayList<>(List.of(503.0, 1902.0, 5544.0, 6183.0)),
                                new ArrayList<>(List.of(0.91, 1.16, 0.84, 1.05))),
                        new PercentCapitalCallTierAdjuster(-12.2),
                        new MinimumCapitalCallTierAdjuster(17.3),
                        new CapCapitalCallTierAdjuster(26692.0))),
                new ArrayList<>(),
                0.9,
                64339.2);
    }
}
