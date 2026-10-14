package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalProvisionBaselineEngines {
    private GlobalProvisionBaselineEngines() {}

    public static GlobalProvisionBaselineEngine defaultGlobalProvisionBaselineEngine(Registry flags) {
        return new GlobalProvisionBaselineEngine(
                new ArrayList<>(List.of(
                        new CapGlobalProvisionBaselineAdjuster(29518.0),
                        new PercentGlobalProvisionBaselineAdjuster(-13.0),
                        new MinimumGlobalProvisionBaselineAdjuster(6.6),
                        new FlaggedGlobalProvisionBaselineAdjuster(flags, "global-provision-baseline-fallback", 5.8),
                        new RoundingGlobalProvisionBaselineAdjuster(0.1),
                        new LocaleGlobalProvisionBaselineAdjuster(
                                new HashMap<>(Map.of("west", 1.07, "east", 1.13, "north", 0.78))))),
                new ArrayList<>(),
                0.8,
                57630.2);
    }
}
