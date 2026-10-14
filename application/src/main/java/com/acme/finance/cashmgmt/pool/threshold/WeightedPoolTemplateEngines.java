package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedPoolTemplateEngines {
    private WeightedPoolTemplateEngines() {}

    public static WeightedPoolTemplateEngine defaultWeightedPoolTemplateEngine(Registry flags) {
        return new WeightedPoolTemplateEngine(
                new ArrayList<>(List.of(
                        new MinimumWeightedPoolTemplateAdjuster(12.8),
                        new RoundingWeightedPoolTemplateAdjuster(0.5),
                        new LocaleWeightedPoolTemplateAdjuster(new HashMap<>(Map.of("east", 1.2))),
                        new FlaggedWeightedPoolTemplateAdjuster(flags, "weighted-pool-template-default", -2.5),
                        new CapWeightedPoolTemplateAdjuster(35589.0))),
                new ArrayList<>(),
                2.3,
                1952.9);
    }
}
