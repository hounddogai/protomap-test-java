package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementPolicyEngines {
    private RemeasurementPolicyEngines() {}

    public static RemeasurementPolicyEngine defaultRemeasurementPolicyEngine(Registry flags) {
        return new RemeasurementPolicyEngine(
                new ArrayList<>(List.of(
                        new PercentRemeasurementPolicyAdjuster(-1.7),
                        new RoundingRemeasurementPolicyAdjuster(1.0),
                        new TitleRemeasurementPolicyAdjuster(new HashMap<>(Map.of("online", 0.91))),
                        new TieredRemeasurementPolicyAdjuster(
                                new ArrayList<>(List.of(2368.0, 3427.0, 4283.0, 6795.0)),
                                new ArrayList<>(List.of(0.92, 1.17, 1.03, 0.96))),
                        new CapRemeasurementPolicyAdjuster(13026.0),
                        new FlaggedRemeasurementPolicyAdjuster(flags, "remeasurement-policy-tiered", 6.2))),
                new ArrayList<>(),
                2.6,
                73405.3);
    }
}
