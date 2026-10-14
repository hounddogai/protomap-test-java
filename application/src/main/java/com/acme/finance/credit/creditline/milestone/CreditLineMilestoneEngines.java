package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CreditLineMilestoneEngines {
    private CreditLineMilestoneEngines() {}

    public static CreditLineMilestoneEngine defaultCreditLineMilestoneEngine(Registry flags) {
        return new CreditLineMilestoneEngine(
                new ArrayList<>(List.of(
                        new CapCreditLineMilestoneAdjuster(19360.0),
                        new MinimumCreditLineMilestoneAdjuster(36.5),
                        new FlaggedCreditLineMilestoneAdjuster(flags, "credit-line-milestone-capped", -0.4))),
                new ArrayList<>(),
                3.5,
                95463.7);
    }
}
