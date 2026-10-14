package com.acme.finance.investor.capitalcall.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CapitalCallQuotaEngines {
    private CapitalCallQuotaEngines() {}

    public static CapitalCallQuotaEngine defaultCapitalCallQuotaEngine() {
        return new CapitalCallQuotaEngine(
                new ArrayList<>(List.of(
                        new RoundingCapitalCallQuotaAdjuster(0.1),
                        new CategoryCapitalCallQuotaAdjuster(new HashMap<>(Map.of("retail", 1.11))),
                        new CapitalCallQuotaRatioOffsetAdjuster(1.65),
                        new PercentCapitalCallQuotaAdjuster(-20.8))),
                new ArrayList<>(),
                2.5,
                73961.2);
    }
}
