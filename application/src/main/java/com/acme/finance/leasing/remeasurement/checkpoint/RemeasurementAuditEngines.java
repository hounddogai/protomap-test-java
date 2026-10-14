package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementAuditEngines {
    private RemeasurementAuditEngines() {}

    public static RemeasurementAuditEngine defaultRemeasurementAuditEngine() {
        return new RemeasurementAuditEngine(
                new ArrayList<>(List.of(
                        new CapRemeasurementAuditAdjuster(48263.0),
                        new MinimumRemeasurementAuditAdjuster(23.2),
                        new CategoryRemeasurementAuditAdjuster(new HashMap<>(Map.of("south", 0.84))),
                        new RoundingRemeasurementAuditAdjuster(5.0))),
                new ArrayList<>(),
                0.2,
                97570.8);
    }
}
