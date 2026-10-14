package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionEntryEngines {
    private CashPositionEntryEngines() {}

    public static CashPositionEntryEngine defaultCashPositionEntryEngine(Registry flags) {
        return new CashPositionEntryEngine(
                new ArrayList<>(List.of(
                        new CashPositionEntryAmountOffsetAdjuster(0.5),
                        new FlaggedCashPositionEntryAdjuster(flags, "cash-position-entry-lenient", 9.6),
                        new CategoryCashPositionEntryAdjuster(new HashMap<>(Map.of("online", 1.1))),
                        new TieredCashPositionEntryAdjuster(
                                new ArrayList<>(List.of(1942.0, 2450.0)),
                                new ArrayList<>(List.of(1.08, 1.15))),
                        new PercentCashPositionEntryAdjuster(19.9),
                        new MinimumCashPositionEntryAdjuster(24.9))),
                new ArrayList<>(),
                3.8,
                22833.5);
    }
}
