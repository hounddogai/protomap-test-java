package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitScoreEngines {
    private SpendLimitScoreEngines() {}

    public static SpendLimitScoreEngine defaultSpendLimitScoreEngine(Registry flags) {
        return new SpendLimitScoreEngine(
                new ArrayList<>(List.of(
                        new NameSpendLimitScoreAdjuster(new HashMap<>(Map.of("south", 0.98))),
                        new RoundingSpendLimitScoreAdjuster(0.05),
                        new SpendLimitScoreCeilingOffsetAdjuster(0.77),
                        new MinimumSpendLimitScoreAdjuster(16.2),
                        new FlaggedSpendLimitScoreAdjuster(flags, "spend-limit-score-seasonal", 1.1))),
                new ArrayList<>(),
                1.8,
                13312.7);
    }
}
