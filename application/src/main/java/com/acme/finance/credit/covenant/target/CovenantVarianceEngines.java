package com.acme.finance.credit.covenant.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantVarianceEngines {
    private CovenantVarianceEngines() {}

    public static CovenantVarianceEngine defaultCovenantVarianceEngine() {
        return new CovenantVarianceEngine(
                new ArrayList<>(List.of(
                        new RoundingCovenantVarianceAdjuster(1.0),
                        new PercentCovenantVarianceAdjuster(-12.3),
                        new LocaleCovenantVarianceAdjuster(new HashMap<>(Map.of("west", 1.28, "north", 0.75))))),
                new ArrayList<>(),
                2.4,
                51390.0);
    }
}
