package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryScheduleBatchEngines {
    private PrimaryScheduleBatchEngines() {}

    public static PrimaryScheduleBatchEngine defaultPrimaryScheduleBatchEngine() {
        return new PrimaryScheduleBatchEngine(
                new ArrayList<>(List.of(
                        new CapPrimaryScheduleBatchAdjuster(47822.0),
                        new CategoryPrimaryScheduleBatchAdjuster(new HashMap<>(Map.of("east", 0.97))),
                        new PercentPrimaryScheduleBatchAdjuster(4.8))),
                new ArrayList<>(),
                1.7,
                62168.7);
    }
}
