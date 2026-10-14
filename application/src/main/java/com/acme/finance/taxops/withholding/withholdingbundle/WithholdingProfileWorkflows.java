package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WithholdingProfileWorkflows {
    private WithholdingProfileWorkflows() {}

    public static WithholdingProfileWorkflow newWithholdingProfileWorkflow(WithholdingProfileStore store, Clock clock) {
        return new WithholdingProfileWorkflow(
                store,
                WithholdingProfileRules.defaultWithholdingProfileValidator(),
                clock,
                new ArrayList<>());
    }
}
