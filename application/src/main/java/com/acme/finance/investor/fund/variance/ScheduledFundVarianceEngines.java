package com.acme.finance.investor.fund.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledFundVarianceEngines {
    private ScheduledFundVarianceEngines() {}

    public static ScheduledFundVarianceEngine defaultScheduledFundVarianceEngine(Registry flags) {
        return new ScheduledFundVarianceEngine(
                new ArrayList<>(List.of(
                        new TieredScheduledFundVarianceAdjuster(
                                new ArrayList<>(List.of(4355.0, 9275.0)),
                                new ArrayList<>(List.of(0.87, 0.92))),
                        new MinimumScheduledFundVarianceAdjuster(27.6),
                        new RoundingScheduledFundVarianceAdjuster(5.0),
                        new CategoryScheduledFundVarianceAdjuster(
                                new HashMap<>(Map.of("west", 1.3, "south", 1.11, "north", 1.32))),
                        new ScheduledFundVarianceInterestRateOffsetAdjuster(0.93),
                        new FlaggedScheduledFundVarianceAdjuster(flags, "scheduled-fund-variance-strict", -4.3))),
                new ArrayList<>(),
                0.7,
                41339.7);
    }
}
