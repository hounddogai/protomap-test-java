package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantRollupEngines {
    private CovenantRollupEngines() {}

    public static CovenantRollupEngine defaultCovenantRollupEngine(Registry flags) {
        return new CovenantRollupEngine(
                new ArrayList<>(List.of(
                        new RoundingCovenantRollupAdjuster(0.5),
                        new TieredCovenantRollupAdjuster(
                                new ArrayList<>(List.of(722.0, 9373.0)),
                                new ArrayList<>(List.of(0.87, 1.07))),
                        new NameCovenantRollupAdjuster(new HashMap<>(Map.of("east", 1.26, "south", 0.83, "online", 0.98))),
                        new FlaggedCovenantRollupAdjuster(flags, "covenant-rollup-default", -4.5))),
                new ArrayList<>(),
                0.9,
                88599.0);
    }
}
