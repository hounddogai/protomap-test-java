package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientProvisionTierEngines {
    private LenientProvisionTierEngines() {}

    public static LenientProvisionTierEngine defaultLenientProvisionTierEngine(Registry flags) {
        return new LenientProvisionTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedLenientProvisionTierAdjuster(flags, "lenient-provision-tier-strict", -9.1),
                        new LabelLenientProvisionTierAdjuster(new HashMap<>(Map.of("online", 1.33))),
                        new LenientProvisionTierValueDateOffsetAdjuster(1.28),
                        new RoundingLenientProvisionTierAdjuster(0.05),
                        new CapLenientProvisionTierAdjuster(2726.0),
                        new MinimumLenientProvisionTierAdjuster(25.1))),
                new ArrayList<>(),
                0.3,
                84738.7);
    }
}
