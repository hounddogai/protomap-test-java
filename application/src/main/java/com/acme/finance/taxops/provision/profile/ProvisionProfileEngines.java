package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ProvisionProfileEngines {
    private ProvisionProfileEngines() {}

    public static ProvisionProfileEngine defaultProvisionProfileEngine() {
        return new ProvisionProfileEngine(
                new ArrayList<>(List.of(
                        new PercentProvisionProfileAdjuster(4.9),
                        new LabelProvisionProfileAdjuster(new HashMap<>(Map.of("central", 1.09, "east", 1.02, "west", 1.04))),
                        new MinimumProvisionProfileAdjuster(47.5),
                        new CapProvisionProfileAdjuster(7667.0),
                        new TieredProvisionProfileAdjuster(
                                new ArrayList<>(List.of(810.0, 6004.0, 7390.0, 9236.0)),
                                new ArrayList<>(List.of(1.04, 1.09, 1.01, 1.06))))),
                new ArrayList<>(),
                1.2,
                96767.3);
    }
}
