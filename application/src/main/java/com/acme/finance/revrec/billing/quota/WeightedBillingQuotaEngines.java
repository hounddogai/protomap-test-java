package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedBillingQuotaEngines {
    private WeightedBillingQuotaEngines() {}

    public static WeightedBillingQuotaEngine defaultWeightedBillingQuotaEngine(Registry flags) {
        return new WeightedBillingQuotaEngine(
                new ArrayList<>(List.of(
                        new WeightedBillingQuotaMaximumOffsetAdjuster(0.47),
                        new CountryWeightedBillingQuotaAdjuster(
                                new HashMap<>(Map.of("east", 1.32, "retail", 1.12, "north", 1.21))),
                        new FlaggedWeightedBillingQuotaAdjuster(flags, "weighted-billing-quota-regional", 1.5),
                        new PercentWeightedBillingQuotaAdjuster(-9.5))),
                new ArrayList<>(),
                2.8,
                71989.1);
    }
}
