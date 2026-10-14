package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedProvisionTierEngines {
    private WeightedProvisionTierEngines() {}

    public static WeightedProvisionTierEngine defaultWeightedProvisionTierEngine(Registry flags) {
        return new WeightedProvisionTierEngine(
                new ArrayList<>(List.of(
                        new MinimumWeightedProvisionTierAdjuster(29.6),
                        new TieredWeightedProvisionTierAdjuster(
                                new ArrayList<>(List.of(2212.0, 7434.0, 7840.0, 7853.0)),
                                new ArrayList<>(List.of(0.95, 0.92, 1.16, 1.16))),
                        new FlaggedWeightedProvisionTierAdjuster(flags, "weighted-provision-tier-scheduled", -9.6),
                        new RoundingWeightedProvisionTierAdjuster(0.5),
                        new WeightedProvisionTierFxRateOffsetAdjuster(0.81),
                        new PercentWeightedProvisionTierAdjuster(16.6))),
                new ArrayList<>(),
                3.2,
                60027.9);
    }
}
