package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RenewalProfileWorkflows {
    private RenewalProfileWorkflows() {}

    public static RenewalProfileService newRenewalProfileService(RenewalProfileStore store, Clock clock) {
        return new RenewalProfileService(
                store,
                RenewalProfileRules.defaultRenewalProfileValidator(),
                clock,
                new ArrayList<>());
    }
}
