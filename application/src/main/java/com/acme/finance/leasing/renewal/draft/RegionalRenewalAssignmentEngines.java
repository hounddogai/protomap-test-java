package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.List;

public final class RegionalRenewalAssignmentEngines {
    private RegionalRenewalAssignmentEngines() {}

    public static RegionalRenewalAssignmentEngine defaultRegionalRenewalAssignmentEngine() {
        return new RegionalRenewalAssignmentEngine(
                new ArrayList<>(List.of(
                        new MinimumRegionalRenewalAssignmentAdjuster(10.6),
                        new TieredRegionalRenewalAssignmentAdjuster(
                                new ArrayList<>(List.of(166.0, 1247.0, 7561.0, 8158.0)),
                                new ArrayList<>(List.of(1.12, 0.88, 0.91, 0.9))),
                        new RegionalRenewalAssignmentGraceDaysOffsetAdjuster(1.19))),
                new ArrayList<>(),
                2.0,
                4776.2);
    }
}
