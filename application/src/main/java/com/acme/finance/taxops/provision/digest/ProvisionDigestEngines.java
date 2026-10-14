package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ProvisionDigestEngines {
    private ProvisionDigestEngines() {}

    public static ProvisionDigestEngine defaultProvisionDigestEngine(Registry flags) {
        return new ProvisionDigestEngine(
                new ArrayList<>(List.of(
                        new CategoryProvisionDigestAdjuster(new HashMap<>(Map.of("north", 0.89))),
                        new MinimumProvisionDigestAdjuster(31.3),
                        new FlaggedProvisionDigestAdjuster(flags, "provision-digest-fallback", -3.4),
                        new CapProvisionDigestAdjuster(39279.0),
                        new RoundingProvisionDigestAdjuster(0.25))),
                new ArrayList<>(),
                2.6,
                4627.2);
    }
}
