package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionRecordEngines {
    private CashPositionRecordEngines() {}

    public static CashPositionRecordEngine defaultCashPositionRecordEngine() {
        return new CashPositionRecordEngine(
                new ArrayList<>(List.of(
                        new PercentCashPositionRecordAdjuster(8.6),
                        new NameCashPositionRecordAdjuster(new HashMap<>(Map.of("retail", 1.06, "north", 1.16))),
                        new RoundingCashPositionRecordAdjuster(0.25))),
                new ArrayList<>(),
                1.1,
                64720.7);
    }
}
