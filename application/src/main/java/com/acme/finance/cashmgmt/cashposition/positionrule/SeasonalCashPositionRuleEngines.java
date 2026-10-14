package com.acme.finance.cashmgmt.cashposition.positionrule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalCashPositionRuleEngines {
    private SeasonalCashPositionRuleEngines() {}

    public static SeasonalCashPositionRuleEngine defaultSeasonalCashPositionRuleEngine(Registry flags) {
        return new SeasonalCashPositionRuleEngine(
                new ArrayList<>(List.of(
                        new FlaggedSeasonalCashPositionRuleAdjuster(flags, "seasonal-cash-position-rule-rolling", -4.3),
                        new TieredSeasonalCashPositionRuleAdjuster(
                                new ArrayList<>(List.of(258.0, 416.0, 1936.0, 9501.0)),
                                new ArrayList<>(List.of(0.92, 1.11, 1.15, 0.94))),
                        new SeasonalCashPositionRuleQuantityOffsetAdjuster(1.98),
                        new MinimumSeasonalCashPositionRuleAdjuster(38.2),
                        new PercentSeasonalCashPositionRuleAdjuster(9.7))),
                new ArrayList<>(),
                4.6,
                58880.9);
    }
}
