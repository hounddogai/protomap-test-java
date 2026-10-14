package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RenewalTierWorkflows {
    private RenewalTierWorkflows() {}

    public static RenewalTierDesk newRenewalTierDesk(RenewalTierStore store, Clock clock) {
        return new RenewalTierDesk(store, RenewalTierRules.defaultRenewalTierValidator(), clock, new ArrayList<>());
    }
}
