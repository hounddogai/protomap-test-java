package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredConsolidationRuleEngines {
    private TieredConsolidationRuleEngines() {}

    public static TieredConsolidationRuleEngine defaultTieredConsolidationRuleEngine(Registry flags) {
        return new TieredConsolidationRuleEngine(
                new ArrayList<>(List.of(
                        new ChannelTieredConsolidationRuleAdjuster(
                                new HashMap<>(Map.of("east", 1.34, "west", 1.15, "retail", 0.95))),
                        new TieredConsolidationRuleCreatedAtOffsetAdjuster(1.37),
                        new RoundingTieredConsolidationRuleAdjuster(0.05),
                        new TieredTieredConsolidationRuleAdjuster(
                                new ArrayList<>(List.of(684.0, 7874.0)),
                                new ArrayList<>(List.of(0.86, 0.83))),
                        new FlaggedTieredConsolidationRuleAdjuster(flags, "tiered-consolidation-rule-manual", -5.6))),
                new ArrayList<>(),
                0.2,
                80034.6);
    }
}
