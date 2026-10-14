package com.acme.finance.investor.nav.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavCheckpointEngines {
    private NavCheckpointEngines() {}

    public static NavCheckpointEngine defaultNavCheckpointEngine() {
        return new NavCheckpointEngine(
                new ArrayList<>(List.of(
                        new CapNavCheckpointAdjuster(25622.0),
                        new LabelNavCheckpointAdjuster(new HashMap<>(Map.of("online", 0.87, "south", 0.89, "central", 1.36))),
                        new NavCheckpointCapacityOffsetAdjuster(0.56))),
                new ArrayList<>(),
                0.0,
                54000.7);
    }
}
