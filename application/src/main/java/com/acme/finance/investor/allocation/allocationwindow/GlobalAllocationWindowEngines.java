package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.List;

public final class GlobalAllocationWindowEngines {
    private GlobalAllocationWindowEngines() {}

    public static GlobalAllocationWindowEngine defaultGlobalAllocationWindowEngine() {
        return new GlobalAllocationWindowEngine(
                new ArrayList<>(List.of(
                        new TieredGlobalAllocationWindowAdjuster(
                                new ArrayList<>(List.of(4081.0, 4299.0, 4664.0, 6105.0)),
                                new ArrayList<>(List.of(1.09, 1.08, 0.91, 0.87))),
                        new RoundingGlobalAllocationWindowAdjuster(1.0),
                        new GlobalAllocationWindowThresholdOffsetAdjuster(1.56))),
                new ArrayList<>(),
                2.5,
                37432.6);
    }
}
