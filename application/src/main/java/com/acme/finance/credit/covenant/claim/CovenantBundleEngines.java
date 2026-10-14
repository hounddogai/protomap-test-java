package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantBundleEngines {
    private CovenantBundleEngines() {}

    public static CovenantBundleEngine defaultCovenantBundleEngine(Registry flags) {
        return new CovenantBundleEngine(
                new ArrayList<>(List.of(
                        new CovenantBundleScoreOffsetAdjuster(1.62),
                        new FlaggedCovenantBundleAdjuster(flags, "covenant-bundle-tiered", 3.5),
                        new RoundingCovenantBundleAdjuster(1.0),
                        new NameCovenantBundleAdjuster(new HashMap<>(Map.of("retail", 1.14, "online", 0.85))),
                        new PercentCovenantBundleAdjuster(9.6))),
                new ArrayList<>(),
                4.6,
                87136.8);
    }
}
