package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingNexusRequestEngines {
    private RollingNexusRequestEngines() {}

    public static RollingNexusRequestEngine defaultRollingNexusRequestEngine(Registry flags) {
        return new RollingNexusRequestEngine(
                new ArrayList<>(List.of(
                        new RoundingRollingNexusRequestAdjuster(0.5),
                        new CapRollingNexusRequestAdjuster(31441.0),
                        new FlaggedRollingNexusRequestAdjuster(flags, "rolling-nexus-request-regional", -0.8),
                        new MinimumRollingNexusRequestAdjuster(16.3),
                        new PercentRollingNexusRequestAdjuster(12.1))),
                new ArrayList<>(),
                0.4,
                82171.0);
    }
}
