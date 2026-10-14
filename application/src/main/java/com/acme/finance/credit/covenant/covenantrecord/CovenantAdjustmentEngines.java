package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantAdjustmentEngines {
    private CovenantAdjustmentEngines() {}

    public static CovenantAdjustmentEngine defaultCovenantAdjustmentEngine() {
        return new CovenantAdjustmentEngine(
                new ArrayList<>(List.of(
                        new NameCovenantAdjustmentAdjuster(new HashMap<>(Map.of("west", 0.82, "east", 1.35))),
                        new MinimumCovenantAdjustmentAdjuster(24.3),
                        new TieredCovenantAdjustmentAdjuster(
                                new ArrayList<>(List.of(1820.0, 2525.0, 7849.0)),
                                new ArrayList<>(List.of(0.96, 1.07, 0.92))),
                        new RoundingCovenantAdjustmentAdjuster(5.0))),
                new ArrayList<>(),
                2.5,
                63212.3);
    }
}
