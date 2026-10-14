package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DeferralExceptionWorkflows {
    private DeferralExceptionWorkflows() {}

    public static DeferralExceptionWorkflow newDeferralExceptionWorkflow(DeferralExceptionStore store, Clock clock) {
        return new DeferralExceptionWorkflow(
                store,
                DeferralExceptionRules.defaultDeferralExceptionValidator(),
                clock,
                new ArrayList<>());
    }
}
