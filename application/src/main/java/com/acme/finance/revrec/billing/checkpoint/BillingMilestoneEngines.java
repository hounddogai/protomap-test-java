package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BillingMilestoneEngines {
    private BillingMilestoneEngines() {}

    public static BillingMilestoneEngine defaultBillingMilestoneEngine(Registry flags) {
        return new BillingMilestoneEngine(
                new ArrayList<>(List.of(
                        new RoundingBillingMilestoneAdjuster(0.25),
                        new FlaggedBillingMilestoneAdjuster(flags, "billing-milestone-lenient", -9.5),
                        new BillingMilestoneVersionOffsetAdjuster(1.76),
                        new PercentBillingMilestoneAdjuster(14.3),
                        new CapBillingMilestoneAdjuster(19975.0))),
                new ArrayList<>(),
                4.8,
                84751.4);
    }
}
