package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultLimitBreachQuotaEngines {
    private DefaultLimitBreachQuotaEngines() {}

    public static DefaultLimitBreachQuotaEngine defaultDefaultLimitBreachQuotaEngine(Registry flags) {
        return new DefaultLimitBreachQuotaEngine(
                new ArrayList<>(List.of(
                        new CapDefaultLimitBreachQuotaAdjuster(41672.0),
                        new TitleDefaultLimitBreachQuotaAdjuster(new HashMap<>(Map.of("north", 0.99))),
                        new DefaultLimitBreachQuotaDurationMinutesOffsetAdjuster(1.22),
                        new FlaggedDefaultLimitBreachQuotaAdjuster(flags, "default-limit-breach-quota-manual", -7.1))),
                new ArrayList<>(),
                1.2,
                7529.6);
    }
}
