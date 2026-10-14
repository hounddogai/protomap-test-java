package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WithholdingDraftWorkflows {
    private WithholdingDraftWorkflows() {}

    public static WithholdingDraftWorkflow newWithholdingDraftWorkflow(WithholdingDraftStore store, Clock clock) {
        return new WithholdingDraftWorkflow(
                store,
                WithholdingDraftRules.defaultWithholdingDraftValidator(),
                clock,
                new ArrayList<>(),
                WithholdingDraftEngines.defaultWithholdingDraftEngine());
    }
}
