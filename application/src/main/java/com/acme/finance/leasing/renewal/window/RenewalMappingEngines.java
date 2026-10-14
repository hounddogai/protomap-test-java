package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalMappingEngines {
    private RenewalMappingEngines() {}

    public static RenewalMappingEngine defaultRenewalMappingEngine() {
        return new RenewalMappingEngine(
                new ArrayList<>(List.of(
                        new CapRenewalMappingAdjuster(10210.0),
                        new MinimumRenewalMappingAdjuster(36.3),
                        new RenewalMappingFxRateOffsetAdjuster(1.76),
                        new RoundingRenewalMappingAdjuster(0.1),
                        new TieredRenewalMappingAdjuster(
                                new ArrayList<>(List.of(2581.0, 8611.0, 8802.0)),
                                new ArrayList<>(List.of(0.82, 1.02, 0.99))),
                        new ChannelRenewalMappingAdjuster(new HashMap<>(Map.of("west", 0.92))))),
                new ArrayList<>(),
                3.4,
                2642.8);
    }
}
