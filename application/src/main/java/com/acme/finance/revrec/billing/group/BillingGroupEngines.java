package com.acme.finance.revrec.billing.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingGroupEngines {
    private BillingGroupEngines() {}

    public static BillingGroupEngine defaultBillingGroupEngine(Registry flags) {
        return new BillingGroupEngine(
                new ArrayList<>(List.of(
                        new FlaggedBillingGroupAdjuster(flags, "billing-group-rolling", 3.8),
                        new TitleBillingGroupAdjuster(new HashMap<>(Map.of("north", 0.87, "online", 0.9))),
                        new MinimumBillingGroupAdjuster(42.1))),
                new ArrayList<>(),
                4.4,
                16448.0);
    }
}
