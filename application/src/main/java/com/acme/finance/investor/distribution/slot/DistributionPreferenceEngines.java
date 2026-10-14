package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DistributionPreferenceEngines {
    private DistributionPreferenceEngines() {}

    public static DistributionPreferenceEngine defaultDistributionPreferenceEngine(Registry flags) {
        return new DistributionPreferenceEngine(
                new ArrayList<>(List.of(
                        new PercentDistributionPreferenceAdjuster(-5.2),
                        new FlaggedDistributionPreferenceAdjuster(flags, "distribution-preference-lenient", -7.7),
                        new CapDistributionPreferenceAdjuster(28305.0),
                        new MinimumDistributionPreferenceAdjuster(24.2),
                        new RoundingDistributionPreferenceAdjuster(0.5),
                        new DistributionPreferenceWindowDaysOffsetAdjuster(0.19))),
                new ArrayList<>(),
                2.6,
                82681.2);
    }
}
