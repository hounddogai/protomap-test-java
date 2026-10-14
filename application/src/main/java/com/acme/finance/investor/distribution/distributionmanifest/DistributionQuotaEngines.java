package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionQuotaEngines {
    private DistributionQuotaEngines() {}

    public static DistributionQuotaEngine defaultDistributionQuotaEngine(Registry flags) {
        return new DistributionQuotaEngine(
                new ArrayList<>(List.of(
                        new MinimumDistributionQuotaAdjuster(20.6),
                        new RoundingDistributionQuotaAdjuster(0.1),
                        new FlaggedDistributionQuotaAdjuster(flags, "distribution-quota-strict", 8.9),
                        new TieredDistributionQuotaAdjuster(
                                new ArrayList<>(List.of(634.0, 5217.0, 8278.0)),
                                new ArrayList<>(List.of(1.05, 0.84, 0.89))),
                        new PercentDistributionQuotaAdjuster(-18.3),
                        new LabelDistributionQuotaAdjuster(new HashMap<>(Map.of("online", 1.12))))),
                new ArrayList<>(),
                3.0,
                65571.6);
    }
}
