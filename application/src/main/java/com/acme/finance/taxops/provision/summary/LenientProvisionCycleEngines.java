package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientProvisionCycleEngines {
    private LenientProvisionCycleEngines() {}

    public static LenientProvisionCycleEngine defaultLenientProvisionCycleEngine(Registry flags) {
        return new LenientProvisionCycleEngine(
                new ArrayList<>(List.of(
                        new FlaggedLenientProvisionCycleAdjuster(flags, "lenient-provision-cycle-tiered", 8.7),
                        new RoundingLenientProvisionCycleAdjuster(0.05),
                        new PercentLenientProvisionCycleAdjuster(21.9))),
                new ArrayList<>(),
                4.6,
                22231.3);
    }
}
