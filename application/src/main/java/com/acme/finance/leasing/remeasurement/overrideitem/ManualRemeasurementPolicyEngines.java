package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class ManualRemeasurementPolicyEngines {
    private ManualRemeasurementPolicyEngines() {}

    public static ManualRemeasurementPolicyEngine defaultManualRemeasurementPolicyEngine() {
        return new ManualRemeasurementPolicyEngine(
                new ArrayList<>(List.of(
                        new CapManualRemeasurementPolicyAdjuster(44149.0),
                        new RoundingManualRemeasurementPolicyAdjuster(0.05),
                        new ManualRemeasurementPolicySequenceOffsetAdjuster(0.64))),
                new ArrayList<>(),
                4.4,
                10894.7);
    }
}
