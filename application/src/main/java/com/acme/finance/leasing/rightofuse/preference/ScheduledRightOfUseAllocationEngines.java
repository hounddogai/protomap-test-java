package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledRightOfUseAllocationEngines {
    private ScheduledRightOfUseAllocationEngines() {}

    public static ScheduledRightOfUseAllocationEngine defaultScheduledRightOfUseAllocationEngine() {
        return new ScheduledRightOfUseAllocationEngine(
                new ArrayList<>(List.of(
                        new TitleScheduledRightOfUseAllocationAdjuster(new HashMap<>(Map.of("central", 0.7, "north", 1.04))),
                        new CapScheduledRightOfUseAllocationAdjuster(40022.0),
                        new ScheduledRightOfUseAllocationAttemptsOffsetAdjuster(0.4))),
                new ArrayList<>(),
                4.0,
                14681.3);
    }
}
