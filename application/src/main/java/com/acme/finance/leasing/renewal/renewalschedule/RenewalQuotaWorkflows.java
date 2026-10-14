package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RenewalQuotaWorkflows {
    private RenewalQuotaWorkflows() {}

    public static RenewalQuotaDesk newRenewalQuotaDesk(RenewalQuotaStore store, Clock clock) {
        return new RenewalQuotaDesk(
                store,
                RenewalQuotaRules.defaultRenewalQuotaValidator(),
                clock,
                new ArrayList<>(),
                RenewalQuotaEngines.defaultRenewalQuotaEngine());
    }
}
