package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedCovenantBatchEngines {
    private WeightedCovenantBatchEngines() {}

    public static WeightedCovenantBatchEngine defaultWeightedCovenantBatchEngine(Registry flags) {
        return new WeightedCovenantBatchEngine(
                new ArrayList<>(List.of(
                        new RoundingWeightedCovenantBatchAdjuster(5.0),
                        new FlaggedWeightedCovenantBatchAdjuster(flags, "weighted-covenant-batch-manual", 10.0),
                        new TieredWeightedCovenantBatchAdjuster(
                                new ArrayList<>(List.of(3093.0, 9922.0)),
                                new ArrayList<>(List.of(0.97, 1.19))),
                        new CountryWeightedCovenantBatchAdjuster(new HashMap<>(Map.of("south", 1.37))))),
                new ArrayList<>(),
                1.3,
                20007.8);
    }
}
