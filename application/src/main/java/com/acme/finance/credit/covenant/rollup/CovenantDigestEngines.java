package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantDigestEngines {
    private CovenantDigestEngines() {}

    public static CovenantDigestEngine defaultCovenantDigestEngine() {
        return new CovenantDigestEngine(
                new ArrayList<>(List.of(
                        new MinimumCovenantDigestAdjuster(34.4),
                        new CovenantDigestEndsAtOffsetAdjuster(0.49),
                        new LabelCovenantDigestAdjuster(new HashMap<>(Map.of("online", 0.94, "north", 0.85, "south", 1.0))))),
                new ArrayList<>(),
                1.9,
                1099.1);
    }
}
