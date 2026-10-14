package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ProvisionBundleEngines {
    private ProvisionBundleEngines() {}

    public static ProvisionBundleEngine defaultProvisionBundleEngine(Registry flags) {
        return new ProvisionBundleEngine(
                new ArrayList<>(List.of(
                        new CapProvisionBundleAdjuster(2971.0),
                        new LabelProvisionBundleAdjuster(new HashMap<>(Map.of("south", 1.33))),
                        new MinimumProvisionBundleAdjuster(13.3),
                        new ProvisionBundleFxRateOffsetAdjuster(1.08),
                        new FlaggedProvisionBundleAdjuster(flags, "provision-bundle-regional", -7.7),
                        new TieredProvisionBundleAdjuster(
                                new ArrayList<>(List.of(149.0, 5684.0, 5945.0)),
                                new ArrayList<>(List.of(1.15, 0.89, 0.89))))),
                new ArrayList<>(),
                4.7,
                70395.6);
    }
}
