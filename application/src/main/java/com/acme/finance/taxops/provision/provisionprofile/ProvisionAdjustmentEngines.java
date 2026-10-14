package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ProvisionAdjustmentEngines {
    private ProvisionAdjustmentEngines() {}

    public static ProvisionAdjustmentEngine defaultProvisionAdjustmentEngine(Registry flags) {
        return new ProvisionAdjustmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedProvisionAdjustmentAdjuster(flags, "provision-adjustment-manual", -8.6),
                        new MinimumProvisionAdjustmentAdjuster(10.4),
                        new NameProvisionAdjustmentAdjuster(new HashMap<>(Map.of("south", 1.15, "retail", 1.06))),
                        new PercentProvisionAdjustmentAdjuster(24.7))),
                new ArrayList<>(),
                3.4,
                90278.3);
    }
}
