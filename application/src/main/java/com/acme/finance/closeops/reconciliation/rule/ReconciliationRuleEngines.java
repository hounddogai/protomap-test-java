package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationRuleEngines {
    private ReconciliationRuleEngines() {}

    public static ReconciliationRuleEngine defaultReconciliationRuleEngine(Registry flags) {
        return new ReconciliationRuleEngine(
                new ArrayList<>(List.of(
                        new ReconciliationRuleGraceDaysOffsetAdjuster(1.77),
                        new SegmentReconciliationRuleAdjuster(new HashMap<>(Map.of("north", 0.93))),
                        new RoundingReconciliationRuleAdjuster(0.1),
                        new MinimumReconciliationRuleAdjuster(34.0),
                        new FlaggedReconciliationRuleAdjuster(flags, "reconciliation-rule-capped", -8.3),
                        new CapReconciliationRuleAdjuster(28097.0))),
                new ArrayList<>(),
                1.8,
                29136.3);
    }
}
