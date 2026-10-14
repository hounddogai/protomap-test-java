package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedCapitalCallTierEngines {
    private WeightedCapitalCallTierEngines() {}

    public static WeightedCapitalCallTierEngine defaultWeightedCapitalCallTierEngine() {
        return new WeightedCapitalCallTierEngine(
                new ArrayList<>(List.of(
                        new WeightedCapitalCallTierFloorValueOffsetAdjuster(1.29),
                        new MinimumWeightedCapitalCallTierAdjuster(2.5),
                        new LocaleWeightedCapitalCallTierAdjuster(
                                new HashMap<>(Map.of("east", 1.25, "south", 1.32, "west", 1.34))),
                        new CapWeightedCapitalCallTierAdjuster(35772.0),
                        new RoundingWeightedCapitalCallTierAdjuster(0.05))),
                new ArrayList<>(),
                3.3,
                43982.4);
    }
}
