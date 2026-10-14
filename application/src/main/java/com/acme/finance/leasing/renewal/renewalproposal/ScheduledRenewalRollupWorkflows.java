package com.acme.finance.leasing.renewal.renewalproposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledRenewalRollupWorkflows {
    private ScheduledRenewalRollupWorkflows() {}

    public static ScheduledRenewalRollupService newScheduledRenewalRollupService(ScheduledRenewalRollupStore store, Clock clock, Registry flags) {
        return new ScheduledRenewalRollupService(
                store,
                ScheduledRenewalRollupRules.defaultScheduledRenewalRollupValidator(),
                clock,
                new ArrayList<>(),
                ScheduledRenewalRollupEngines.defaultScheduledRenewalRollupEngine(flags));
    }
}
