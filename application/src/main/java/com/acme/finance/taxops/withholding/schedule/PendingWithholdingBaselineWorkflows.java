package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingWithholdingBaselineWorkflows {
    private PendingWithholdingBaselineWorkflows() {}

    public static PendingWithholdingBaselineManager newPendingWithholdingBaselineManager(PendingWithholdingBaselineStore store, Clock clock) {
        return new PendingWithholdingBaselineManager(
                store,
                PendingWithholdingBaselineRules.defaultPendingWithholdingBaselineValidator(),
                clock,
                new ArrayList<>());
    }
}
