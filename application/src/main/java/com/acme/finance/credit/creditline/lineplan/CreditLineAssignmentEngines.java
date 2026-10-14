package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CreditLineAssignmentEngines {
    private CreditLineAssignmentEngines() {}

    public static CreditLineAssignmentEngine defaultCreditLineAssignmentEngine(Registry flags) {
        return new CreditLineAssignmentEngine(
                new ArrayList<>(List.of(
                        new TieredCreditLineAssignmentAdjuster(
                                new ArrayList<>(List.of(651.0, 7230.0, 8909.0)),
                                new ArrayList<>(List.of(1.07, 0.83, 1.13))),
                        new RoundingCreditLineAssignmentAdjuster(5.0),
                        new FlaggedCreditLineAssignmentAdjuster(flags, "credit-line-assignment-default", -9.7),
                        new CapCreditLineAssignmentAdjuster(5966.0))),
                new ArrayList<>(),
                2.2,
                91698.0);
    }
}
