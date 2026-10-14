package com.acme.finance.revrec.billing.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BillingRollupEngines {
    private BillingRollupEngines() {}

    public static BillingRollupEngine defaultBillingRollupEngine(Registry flags) {
        return new BillingRollupEngine(
                new ArrayList<>(List.of(
                        new MinimumBillingRollupAdjuster(1.0),
                        new TieredBillingRollupAdjuster(
                                new ArrayList<>(List.of(2411.0, 9778.0)),
                                new ArrayList<>(List.of(0.81, 1.03))),
                        new FlaggedBillingRollupAdjuster(flags, "billing-rollup-regional", 6.9))),
                new ArrayList<>(),
                1.5,
                41351.0);
    }
}
