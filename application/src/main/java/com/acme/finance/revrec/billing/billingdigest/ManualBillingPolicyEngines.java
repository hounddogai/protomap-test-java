package com.acme.finance.revrec.billing.billingdigest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualBillingPolicyEngines {
    private ManualBillingPolicyEngines() {}

    public static ManualBillingPolicyEngine defaultManualBillingPolicyEngine() {
        return new ManualBillingPolicyEngine(
                new ArrayList<>(List.of(
                        new MinimumManualBillingPolicyAdjuster(7.1),
                        new TitleManualBillingPolicyAdjuster(new HashMap<>(Map.of("north", 1.27))),
                        new ManualBillingPolicyBatchSizeOffsetAdjuster(1.63))),
                new ArrayList<>(),
                1.0,
                40968.5);
    }
}
