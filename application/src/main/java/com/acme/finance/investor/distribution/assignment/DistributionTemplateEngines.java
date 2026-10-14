package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionTemplateEngines {
    private DistributionTemplateEngines() {}

    public static DistributionTemplateEngine defaultDistributionTemplateEngine(Registry flags) {
        return new DistributionTemplateEngine(
                new ArrayList<>(List.of(
                        new PercentDistributionTemplateAdjuster(11.4),
                        new CategoryDistributionTemplateAdjuster(
                                new HashMap<>(Map.of("west", 0.95, "central", 1.01, "north", 1.01))),
                        new RoundingDistributionTemplateAdjuster(1.0),
                        new FlaggedDistributionTemplateAdjuster(flags, "distribution-template-strict", 7.9),
                        new MinimumDistributionTemplateAdjuster(11.7))),
                new ArrayList<>(),
                4.1,
                14381.4);
    }
}
