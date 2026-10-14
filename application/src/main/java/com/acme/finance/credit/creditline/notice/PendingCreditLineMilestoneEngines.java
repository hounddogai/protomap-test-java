package com.acme.finance.credit.creditline.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingCreditLineMilestoneEngines {
    private PendingCreditLineMilestoneEngines() {}

    public static PendingCreditLineMilestoneEngine defaultPendingCreditLineMilestoneEngine(Registry flags) {
        return new PendingCreditLineMilestoneEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingCreditLineMilestoneAdjuster(0.05),
                        new FlaggedPendingCreditLineMilestoneAdjuster(flags, "pending-credit-line-milestone-legacy", -4.4),
                        new TitlePendingCreditLineMilestoneAdjuster(
                                new HashMap<>(Map.of("central", 0.72, "east", 1.34, "north", 1.13))),
                        new PercentPendingCreditLineMilestoneAdjuster(-1.1),
                        new PendingCreditLineMilestoneValueDateOffsetAdjuster(0.71))),
                new ArrayList<>(),
                2.6,
                84143.8);
    }
}
