package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionProfileEngines {
    private DistributionProfileEngines() {}

    public static DistributionProfileEngine defaultDistributionProfileEngine(Registry flags) {
        return new DistributionProfileEngine(
                new ArrayList<>(List.of(
                        new MinimumDistributionProfileAdjuster(27.5),
                        new RoundingDistributionProfileAdjuster(5.0),
                        new FlaggedDistributionProfileAdjuster(flags, "distribution-profile-fallback", -4.2),
                        new LabelDistributionProfileAdjuster(new HashMap<>(Map.of("north", 1.2, "central", 1.37))),
                        new CapDistributionProfileAdjuster(48169.0))),
                new ArrayList<>(),
                1.7,
                53450.3);
    }
}
