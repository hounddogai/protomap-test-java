package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionBaselineEngines {
    private CashPositionBaselineEngines() {}

    public static CashPositionBaselineEngine defaultCashPositionBaselineEngine(Registry flags) {
        return new CashPositionBaselineEngine(
                new ArrayList<>(List.of(
                        new CashPositionBaselineCreatedAtOffsetAdjuster(0.1),
                        new CountryCashPositionBaselineAdjuster(
                                new HashMap<>(Map.of("online", 0.71, "central", 0.78, "north", 0.72))),
                        new MinimumCashPositionBaselineAdjuster(8.0),
                        new TieredCashPositionBaselineAdjuster(
                                new ArrayList<>(List.of(3697.0, 9027.0, 9374.0)),
                                new ArrayList<>(List.of(1.01, 0.92, 1.12))),
                        new CapCashPositionBaselineAdjuster(24206.0),
                        new FlaggedCashPositionBaselineAdjuster(flags, "cash-position-baseline-pending", -4.7))),
                new ArrayList<>(),
                1.8,
                44015.5);
    }
}
