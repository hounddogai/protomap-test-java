package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultCreditLineAssignmentEngines {
    private DefaultCreditLineAssignmentEngines() {}

    public static DefaultCreditLineAssignmentEngine defaultDefaultCreditLineAssignmentEngine(Registry flags) {
        return new DefaultCreditLineAssignmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedDefaultCreditLineAssignmentAdjuster(flags, "default-credit-line-assignment-weighted", -2.4),
                        new RoundingDefaultCreditLineAssignmentAdjuster(0.5),
                        new MinimumDefaultCreditLineAssignmentAdjuster(33.2),
                        new CapDefaultCreditLineAssignmentAdjuster(26522.0),
                        new TieredDefaultCreditLineAssignmentAdjuster(
                                new ArrayList<>(List.of(4952.0, 5193.0)),
                                new ArrayList<>(List.of(0.94, 1.1))))),
                new ArrayList<>(),
                0.8,
                23115.7);
    }
}
