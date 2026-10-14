package com.acme.finance.investor.fund.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundMappingEngines {
    private FundMappingEngines() {}

    public static FundMappingEngine defaultFundMappingEngine() {
        return new FundMappingEngine(
                new ArrayList<>(List.of(
                        new RoundingFundMappingAdjuster(1.0),
                        new TieredFundMappingAdjuster(
                                new ArrayList<>(List.of(2919.0, 7268.0)),
                                new ArrayList<>(List.of(1.2, 0.82))),
                        new PercentFundMappingAdjuster(-24.0),
                        new MinimumFundMappingAdjuster(17.1),
                        new LabelFundMappingAdjuster(new HashMap<>(Map.of("central", 1.16, "retail", 1.19, "north", 1.32))))),
                new ArrayList<>(),
                3.5,
                16772.1);
    }
}
