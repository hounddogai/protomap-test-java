package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredWithholdingRuleEngines {
    private TieredWithholdingRuleEngines() {}

    public static TieredWithholdingRuleEngine defaultTieredWithholdingRuleEngine() {
        return new TieredWithholdingRuleEngine(
                new ArrayList<>(List.of(
                        new PercentTieredWithholdingRuleAdjuster(22.6),
                        new MinimumTieredWithholdingRuleAdjuster(14.2),
                        new LocaleTieredWithholdingRuleAdjuster(new HashMap<>(Map.of("east", 1.22))),
                        new RoundingTieredWithholdingRuleAdjuster(0.5))),
                new ArrayList<>(),
                2.2,
                55810.3);
    }
}
