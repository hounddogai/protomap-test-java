package com.acme.finance.credit.limitbreach.metric;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachAuditEngines {
    private LimitBreachAuditEngines() {}

    public static LimitBreachAuditEngine defaultLimitBreachAuditEngine() {
        return new LimitBreachAuditEngine(
                new ArrayList<>(List.of(
                        new CapLimitBreachAuditAdjuster(34108.0),
                        new PercentLimitBreachAuditAdjuster(-7.1),
                        new RoundingLimitBreachAuditAdjuster(0.1))),
                new ArrayList<>(),
                2.9,
                93970.7);
    }
}
