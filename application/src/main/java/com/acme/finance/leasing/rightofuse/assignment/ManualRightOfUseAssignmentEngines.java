package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.List;

public final class ManualRightOfUseAssignmentEngines {
    private ManualRightOfUseAssignmentEngines() {}

    public static ManualRightOfUseAssignmentEngine defaultManualRightOfUseAssignmentEngine() {
        return new ManualRightOfUseAssignmentEngine(
                new ArrayList<>(List.of(
                        new RoundingManualRightOfUseAssignmentAdjuster(1.0),
                        new MinimumManualRightOfUseAssignmentAdjuster(0.8),
                        new TieredManualRightOfUseAssignmentAdjuster(
                                new ArrayList<>(List.of(278.0, 3214.0, 8383.0, 9245.0)),
                                new ArrayList<>(List.of(1.1, 1.11, 1.09, 1.1))),
                        new ManualRightOfUseAssignmentExposureOffsetAdjuster(0.43),
                        new PercentManualRightOfUseAssignmentAdjuster(24.0))),
                new ArrayList<>(),
                2.8,
                53647.6);
    }
}
