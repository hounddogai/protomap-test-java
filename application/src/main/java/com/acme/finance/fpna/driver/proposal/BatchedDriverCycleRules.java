package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;

public final class BatchedDriverCycleRules {
    private BatchedDriverCycleRules() {}

    public static BatchedDriverCycleValidator defaultBatchedDriverCycleValidator() {
        return new BatchedDriverCycleValidator(
                new ArrayList<>(List.of(
                        new BatchedDriverCycleFxRateRangeRule(3.4, 2141.3),
                        new BatchedDriverCycleRequiredGlAccountRule("batched driver cycle needs a value"),
                        new BatchedDriverCycleWindowDaysRangeRule(16, 3600))));
    }
}
