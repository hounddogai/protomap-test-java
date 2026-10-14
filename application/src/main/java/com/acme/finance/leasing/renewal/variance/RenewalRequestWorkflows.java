package com.acme.finance.leasing.renewal.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RenewalRequestWorkflows {
    private RenewalRequestWorkflows() {}

    public static RenewalRequestDesk newRenewalRequestDesk(RenewalRequestStore store, Clock clock) {
        return new RenewalRequestDesk(
                store,
                RenewalRequestRules.defaultRenewalRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
