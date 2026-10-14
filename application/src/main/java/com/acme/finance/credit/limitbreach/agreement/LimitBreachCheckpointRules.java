package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachCheckpointRules {
    private LimitBreachCheckpointRules() {}

    public static LimitBreachCheckpointValidator defaultLimitBreachCheckpointValidator() {
        return new LimitBreachCheckpointValidator(
                new ArrayList<>(List.of(
                        new LimitBreachCheckpointAllowedFiscalPeriodRule(new ArrayList<>(List.of("pending"))),
                        new LimitBreachCheckpointWeightRangeRule(6.2, 4684.9),
                        new LimitBreachCheckpointBatchSizeRangeRule(64, 255))));
    }
}
