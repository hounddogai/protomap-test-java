package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientAllocationEstimateWorkflows {
    private LenientAllocationEstimateWorkflows() {}

    public static LenientAllocationEstimateWorkflow newLenientAllocationEstimateWorkflow(LenientAllocationEstimateStore store, Clock clock) {
        return new LenientAllocationEstimateWorkflow(
                store,
                LenientAllocationEstimateRules.defaultLenientAllocationEstimateValidator(),
                clock,
                new ArrayList<>());
    }
}
