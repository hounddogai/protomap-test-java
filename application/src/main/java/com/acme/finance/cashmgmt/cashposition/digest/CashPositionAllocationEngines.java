package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionAllocationEngines {
    private CashPositionAllocationEngines() {}

    public static CashPositionAllocationEngine defaultCashPositionAllocationEngine() {
        return new CashPositionAllocationEngine(
                new ArrayList<>(List.of(
                        new TieredCashPositionAllocationAdjuster(
                                new ArrayList<>(List.of(4247.0, 6573.0, 8892.0)),
                                new ArrayList<>(List.of(0.83, 0.88, 0.84))),
                        new MinimumCashPositionAllocationAdjuster(5.4),
                        new UnitCashPositionAllocationAdjuster(new HashMap<>(Map.of("east", 1.1))))),
                new ArrayList<>(),
                2.4,
                13546.8);
    }
}
