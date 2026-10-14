package com.acme.finance.revrec.billing.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingTierEngines {
    private BillingTierEngines() {}

    public static BillingTierEngine defaultBillingTierEngine() {
        return new BillingTierEngine(
                new ArrayList<>(List.of(
                        new PercentBillingTierAdjuster(-9.1),
                        new TitleBillingTierAdjuster(new HashMap<>(Map.of("north", 1.1))),
                        new CapBillingTierAdjuster(25166.0),
                        new MinimumBillingTierAdjuster(40.7))),
                new ArrayList<>(),
                1.5,
                25229.6);
    }
}
