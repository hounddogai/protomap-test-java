package com.acme.finance.leasing.renewal.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RenewalWindowWorkflows {
    private RenewalWindowWorkflows() {}

    public static RenewalWindowWorkflow newRenewalWindowWorkflow(RenewalWindowStore store, Clock clock) {
        return new RenewalWindowWorkflow(
                store,
                RenewalWindowRules.defaultRenewalWindowValidator(),
                clock,
                new ArrayList<>());
    }
}
