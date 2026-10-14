package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledCommitmentMetricEngines {
    private ScheduledCommitmentMetricEngines() {}

    public static ScheduledCommitmentMetricEngine defaultScheduledCommitmentMetricEngine() {
        return new ScheduledCommitmentMetricEngine(
                new ArrayList<>(List.of(
                        new PercentScheduledCommitmentMetricAdjuster(-1.1),
                        new CapScheduledCommitmentMetricAdjuster(45851.0),
                        new TitleScheduledCommitmentMetricAdjuster(new HashMap<>(Map.of("north", 1.12))),
                        new TieredScheduledCommitmentMetricAdjuster(
                                new ArrayList<>(List.of(669.0, 3930.0)),
                                new ArrayList<>(List.of(0.96, 0.81))))),
                new ArrayList<>(),
                0.2,
                10778.1);
    }
}
