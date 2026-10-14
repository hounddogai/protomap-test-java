package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EliminationTierEngines {
    private EliminationTierEngines() {}

    public static EliminationTierEngine defaultEliminationTierEngine(Registry flags) {
        return new EliminationTierEngine(
                new ArrayList<>(List.of(
                        new UnitEliminationTierAdjuster(new HashMap<>(Map.of("online", 1.13))),
                        new EliminationTierMaximumOffsetAdjuster(0.05),
                        new FlaggedEliminationTierAdjuster(flags, "elimination-tier-fallback", 6.4),
                        new CapEliminationTierAdjuster(21586.0))),
                new ArrayList<>(),
                1.7,
                85988.6);
    }
}
