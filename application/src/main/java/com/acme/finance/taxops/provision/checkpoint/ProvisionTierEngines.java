package com.acme.finance.taxops.provision.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ProvisionTierEngines {
    private ProvisionTierEngines() {}

    public static ProvisionTierEngine defaultProvisionTierEngine() {
        return new ProvisionTierEngine(
                new ArrayList<>(List.of(
                        new CapProvisionTierAdjuster(4803.0),
                        new RoundingProvisionTierAdjuster(1.0),
                        new TieredProvisionTierAdjuster(
                                new ArrayList<>(List.of(8913.0, 9139.0)),
                                new ArrayList<>(List.of(0.95, 1.07))),
                        new SegmentProvisionTierAdjuster(new HashMap<>(Map.of("east", 0.73))),
                        new MinimumProvisionTierAdjuster(13.7))),
                new ArrayList<>(),
                2.8,
                46777.7);
    }
}
