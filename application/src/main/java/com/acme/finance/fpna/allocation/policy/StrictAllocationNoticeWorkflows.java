package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictAllocationNoticeWorkflows {
    private StrictAllocationNoticeWorkflows() {}

    public static StrictAllocationNoticeWorkflow newStrictAllocationNoticeWorkflow(StrictAllocationNoticeStore store, Clock clock) {
        return new StrictAllocationNoticeWorkflow(
                store,
                StrictAllocationNoticeRules.defaultStrictAllocationNoticeValidator(),
                clock,
                new ArrayList<>(),
                StrictAllocationNoticeEngines.defaultStrictAllocationNoticeEngine());
    }
}
