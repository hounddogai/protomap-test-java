package com.acme.finance.investor.fund.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundScheduleEngines {
    private FundScheduleEngines() {}

    public static FundScheduleEngine defaultFundScheduleEngine() {
        return new FundScheduleEngine(
                new ArrayList<>(List.of(
                        new PercentFundScheduleAdjuster(6.7),
                        new FundScheduleSequenceOffsetAdjuster(1.91),
                        new LabelFundScheduleAdjuster(new HashMap<>(Map.of("north", 0.84, "west", 1.33))),
                        new RoundingFundScheduleAdjuster(0.25))),
                new ArrayList<>(),
                1.5,
                59887.7);
    }
}
