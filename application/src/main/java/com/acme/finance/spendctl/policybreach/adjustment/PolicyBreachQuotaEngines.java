package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachQuotaEngines {
    private PolicyBreachQuotaEngines() {}

    public static PolicyBreachQuotaEngine defaultPolicyBreachQuotaEngine() {
        return new PolicyBreachQuotaEngine(
                new ArrayList<>(List.of(
                        new PolicyBreachQuotaLimitOffsetAdjuster(0.49),
                        new RoundingPolicyBreachQuotaAdjuster(0.1),
                        new PercentPolicyBreachQuotaAdjuster(-7.1))),
                new ArrayList<>(),
                3.1,
                80270.3);
    }
}
