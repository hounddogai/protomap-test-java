package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EliminationBundleEngines {
    private EliminationBundleEngines() {}

    public static EliminationBundleEngine defaultEliminationBundleEngine(Registry flags) {
        return new EliminationBundleEngine(
                new ArrayList<>(List.of(
                        new UnitEliminationBundleAdjuster(new HashMap<>(Map.of("north", 1.17, "retail", 1.21))),
                        new EliminationBundleApprovalLimitOffsetAdjuster(0.61),
                        new PercentEliminationBundleAdjuster(14.4),
                        new MinimumEliminationBundleAdjuster(46.3),
                        new FlaggedEliminationBundleAdjuster(flags, "elimination-bundle-lenient", -3.6))),
                new ArrayList<>(),
                3.7,
                1907.2);
    }
}
