package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BillingCycleEngines {
    private BillingCycleEngines() {}

    public static BillingCycleEngine defaultBillingCycleEngine(Registry flags) {
        return new BillingCycleEngine(
                new ArrayList<>(List.of(
                        new CapBillingCycleAdjuster(47575.0),
                        new TieredBillingCycleAdjuster(
                                new ArrayList<>(List.of(5563.0, 8500.0, 8627.0)),
                                new ArrayList<>(List.of(0.85, 1.11, 1.07))),
                        new BillingCycleAttemptsOffsetAdjuster(1.23),
                        new FlaggedBillingCycleAdjuster(flags, "billing-cycle-manual", -8.6))),
                new ArrayList<>(),
                4.4,
                82403.1);
    }
}
