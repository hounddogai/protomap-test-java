package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AccrualBundleWorkflows {
    private AccrualBundleWorkflows() {}

    public static AccrualBundleWorkflow newAccrualBundleWorkflow(AccrualBundleStore store, Clock clock) {
        return new AccrualBundleWorkflow(
                store,
                AccrualBundleRules.defaultAccrualBundleValidator(),
                clock,
                new ArrayList<>());
    }
}
