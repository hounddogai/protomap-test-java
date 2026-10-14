package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryAllocationProfileWorkflows {
    private PrimaryAllocationProfileWorkflows() {}

    public static PrimaryAllocationProfileManager newPrimaryAllocationProfileManager(PrimaryAllocationProfileStore store, Clock clock) {
        return new PrimaryAllocationProfileManager(
                store,
                PrimaryAllocationProfileRules.defaultPrimaryAllocationProfileValidator(),
                clock,
                new ArrayList<>());
    }
}
