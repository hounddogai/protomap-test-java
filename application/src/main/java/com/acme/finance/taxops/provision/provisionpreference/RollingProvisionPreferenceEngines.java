package com.acme.finance.taxops.provision.provisionpreference;

import java.util.ArrayList;
import java.util.List;

public final class RollingProvisionPreferenceEngines {
    private RollingProvisionPreferenceEngines() {}

    public static RollingProvisionPreferenceEngine defaultRollingProvisionPreferenceEngine() {
        return new RollingProvisionPreferenceEngine(
                new ArrayList<>(List.of(
                        new RoundingRollingProvisionPreferenceAdjuster(1.0),
                        new TieredRollingProvisionPreferenceAdjuster(
                                new ArrayList<>(List.of(650.0, 5874.0, 6637.0)),
                                new ArrayList<>(List.of(0.93, 1.2, 0.97))),
                        new RollingProvisionPreferenceBudgetOffsetAdjuster(1.61),
                        new MinimumRollingProvisionPreferenceAdjuster(8.8))),
                new ArrayList<>(),
                2.8,
                90725.4);
    }
}
