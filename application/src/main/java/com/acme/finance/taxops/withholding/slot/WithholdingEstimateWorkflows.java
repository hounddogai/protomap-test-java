package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WithholdingEstimateWorkflows {
    private WithholdingEstimateWorkflows() {}

    public static WithholdingEstimateDesk newWithholdingEstimateDesk(WithholdingEstimateStore store, Clock clock) {
        return new WithholdingEstimateDesk(
                store,
                WithholdingEstimateRules.defaultWithholdingEstimateValidator(),
                clock,
                new ArrayList<>());
    }
}
