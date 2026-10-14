package com.acme.finance.leasing.lease.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeasePreferenceEngines {
    private LeasePreferenceEngines() {}

    public static LeasePreferenceEngine defaultLeasePreferenceEngine() {
        return new LeasePreferenceEngine(
                new ArrayList<>(List.of(
                        new MinimumLeasePreferenceAdjuster(39.4),
                        new RoundingLeasePreferenceAdjuster(0.1),
                        new CategoryLeasePreferenceAdjuster(new HashMap<>(Map.of("online", 1.33, "south", 0.8))))),
                new ArrayList<>(),
                2.2,
                48786.3);
    }
}
