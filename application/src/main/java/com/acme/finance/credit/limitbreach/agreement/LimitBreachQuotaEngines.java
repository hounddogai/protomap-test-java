package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LimitBreachQuotaEngines {
    private LimitBreachQuotaEngines() {}

    public static LimitBreachQuotaEngine defaultLimitBreachQuotaEngine(Registry flags) {
        return new LimitBreachQuotaEngine(
                new ArrayList<>(List.of(
                        new MinimumLimitBreachQuotaAdjuster(41.9),
                        new PercentLimitBreachQuotaAdjuster(10.3),
                        new TieredLimitBreachQuotaAdjuster(
                                new ArrayList<>(List.of(2529.0, 3589.0, 3915.0)),
                                new ArrayList<>(List.of(1.02, 1.19, 0.9))),
                        new LimitBreachQuotaCostOffsetAdjuster(1.18),
                        new RoundingLimitBreachQuotaAdjuster(0.05),
                        new FlaggedLimitBreachQuotaAdjuster(flags, "limit-breach-quota-weighted", 3.3))),
                new ArrayList<>(),
                3.3,
                49327.8);
    }
}
