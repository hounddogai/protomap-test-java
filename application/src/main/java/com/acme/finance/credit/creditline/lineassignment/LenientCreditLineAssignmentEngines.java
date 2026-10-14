package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.List;

public final class LenientCreditLineAssignmentEngines {
    private LenientCreditLineAssignmentEngines() {}

    public static LenientCreditLineAssignmentEngine defaultLenientCreditLineAssignmentEngine() {
        return new LenientCreditLineAssignmentEngine(
                new ArrayList<>(List.of(
                        new TieredLenientCreditLineAssignmentAdjuster(
                                new ArrayList<>(List.of(1733.0, 3047.0)),
                                new ArrayList<>(List.of(0.85, 1.12))),
                        new MinimumLenientCreditLineAssignmentAdjuster(28.1),
                        new RoundingLenientCreditLineAssignmentAdjuster(0.05))),
                new ArrayList<>(),
                1.5,
                1652.7);
    }
}
