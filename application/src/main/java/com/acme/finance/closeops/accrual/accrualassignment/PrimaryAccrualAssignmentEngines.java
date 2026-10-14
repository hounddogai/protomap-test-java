package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryAccrualAssignmentEngines {
    private PrimaryAccrualAssignmentEngines() {}

    public static PrimaryAccrualAssignmentEngine defaultPrimaryAccrualAssignmentEngine() {
        return new PrimaryAccrualAssignmentEngine(
                new ArrayList<>(List.of(
                        new RoundingPrimaryAccrualAssignmentAdjuster(0.05),
                        new PercentPrimaryAccrualAssignmentAdjuster(11.4),
                        new CapPrimaryAccrualAssignmentAdjuster(39475.0),
                        new TieredPrimaryAccrualAssignmentAdjuster(
                                new ArrayList<>(List.of(6305.0, 7965.0)),
                                new ArrayList<>(List.of(0.94, 0.93))),
                        new MinimumPrimaryAccrualAssignmentAdjuster(24.7),
                        new PrimaryAccrualAssignmentBatchSizeOffsetAdjuster(1.9))),
                new ArrayList<>(),
                4.2,
                33717.9);
    }
}
