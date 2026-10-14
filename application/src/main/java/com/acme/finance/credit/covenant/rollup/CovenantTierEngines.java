package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CovenantTierEngines {
    private CovenantTierEngines() {}

    public static CovenantTierEngine defaultCovenantTierEngine(Registry flags) {
        return new CovenantTierEngine(
                new ArrayList<>(List.of(
                        new CovenantTierScoreOffsetAdjuster(0.65),
                        new FlaggedCovenantTierAdjuster(flags, "covenant-tier-weighted", -9.6),
                        new TieredCovenantTierAdjuster(
                                new ArrayList<>(List.of(3588.0, 9854.0)),
                                new ArrayList<>(List.of(1.05, 0.82))),
                        new RoundingCovenantTierAdjuster(0.1),
                        new CapCovenantTierAdjuster(34473.0))),
                new ArrayList<>(),
                1.3,
                4152.5);
    }
}
