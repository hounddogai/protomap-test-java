package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimarySweepRuleEngines {
    private PrimarySweepRuleEngines() {}

    public static PrimarySweepRuleEngine defaultPrimarySweepRuleEngine(Registry flags) {
        return new PrimarySweepRuleEngine(
                new ArrayList<>(List.of(
                        new CapPrimarySweepRuleAdjuster(44403.0),
                        new TieredPrimarySweepRuleAdjuster(
                                new ArrayList<>(List.of(1021.0, 2966.0, 6620.0, 7925.0)),
                                new ArrayList<>(List.of(0.98, 0.99, 0.83, 1.05))),
                        new SourcePrimarySweepRuleAdjuster(new HashMap<>(Map.of("south", 1.28, "retail", 0.99))),
                        new FlaggedPrimarySweepRuleAdjuster(flags, "primary-sweep-rule-seasonal", 2.1),
                        new MinimumPrimarySweepRuleAdjuster(32.5))),
                new ArrayList<>(),
                2.9,
                23722.3);
    }
}
