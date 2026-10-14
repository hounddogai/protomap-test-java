package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientConsolidationRuleEngines {
    private LenientConsolidationRuleEngines() {}

    public static LenientConsolidationRuleEngine defaultLenientConsolidationRuleEngine(Registry flags) {
        return new LenientConsolidationRuleEngine(
                new ArrayList<>(List.of(
                        new CapLenientConsolidationRuleAdjuster(47087.0),
                        new FlaggedLenientConsolidationRuleAdjuster(flags, "lenient-consolidation-rule-fallback", -5.0),
                        new LenientConsolidationRuleRatioOffsetAdjuster(0.42),
                        new LabelLenientConsolidationRuleAdjuster(
                                new HashMap<>(Map.of("central", 1.07, "west", 0.79, "online", 0.83))))),
                new ArrayList<>(),
                4.2,
                22613.7);
    }
}
