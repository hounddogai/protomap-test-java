package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientProvisionBundleEngines {
    private LenientProvisionBundleEngines() {}

    public static LenientProvisionBundleEngine defaultLenientProvisionBundleEngine(Registry flags) {
        return new LenientProvisionBundleEngine(
                new ArrayList<>(List.of(
                        new MinimumLenientProvisionBundleAdjuster(27.2),
                        new RoundingLenientProvisionBundleAdjuster(0.1),
                        new PercentLenientProvisionBundleAdjuster(-22.2),
                        new LenientProvisionBundleRatioOffsetAdjuster(1.12),
                        new FlaggedLenientProvisionBundleAdjuster(flags, "lenient-provision-bundle-regional", 4.1),
                        new CapLenientProvisionBundleAdjuster(12868.0))),
                new ArrayList<>(),
                4.5,
                13858.9);
    }
}
