package com.acme.finance.fpna.allocation.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedAllocationProfileWorkflows {
    private CappedAllocationProfileWorkflows() {}

    public static CappedAllocationProfileWorkflow newCappedAllocationProfileWorkflow(CappedAllocationProfileStore store, Clock clock) {
        return new CappedAllocationProfileWorkflow(
                store,
                CappedAllocationProfileRules.defaultCappedAllocationProfileValidator(),
                clock,
                new ArrayList<>(),
                CappedAllocationProfileEngines.defaultCappedAllocationProfileEngine());
    }
}
