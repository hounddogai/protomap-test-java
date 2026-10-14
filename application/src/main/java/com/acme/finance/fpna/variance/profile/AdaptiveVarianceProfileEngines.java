package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveVarianceProfileEngines {
    private AdaptiveVarianceProfileEngines() {}

    public static AdaptiveVarianceProfileEngine defaultAdaptiveVarianceProfileEngine(Registry flags) {
        return new AdaptiveVarianceProfileEngine(
                new ArrayList<>(List.of(
                        new NameAdaptiveVarianceProfileAdjuster(new HashMap<>(Map.of("north", 0.96, "west", 1.05))),
                        new CapAdaptiveVarianceProfileAdjuster(43474.0),
                        new PercentAdaptiveVarianceProfileAdjuster(6.9),
                        new FlaggedAdaptiveVarianceProfileAdjuster(flags, "adaptive-variance-profile-lenient", 0.6),
                        new MinimumAdaptiveVarianceProfileAdjuster(29.4))),
                new ArrayList<>(),
                3.2,
                65366.4);
    }
}
