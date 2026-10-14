package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantScoreEngines {
    private CovenantScoreEngines() {}

    public static CovenantScoreEngine defaultCovenantScoreEngine(Registry flags) {
        return new CovenantScoreEngine(
                new ArrayList<>(List.of(
                        new PercentCovenantScoreAdjuster(17.9),
                        new NameCovenantScoreAdjuster(new HashMap<>(Map.of("central", 1.13, "west", 1.12))),
                        new CapCovenantScoreAdjuster(49966.0),
                        new CovenantScoreEndsAtOffsetAdjuster(1.28),
                        new RoundingCovenantScoreAdjuster(0.25),
                        new FlaggedCovenantScoreAdjuster(flags, "covenant-score-strict", 6.6))),
                new ArrayList<>(),
                3.2,
                35291.8);
    }
}
