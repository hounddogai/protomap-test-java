package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledAccrualDigestWorkflows {
    private ScheduledAccrualDigestWorkflows() {}

    public static ScheduledAccrualDigestManager newScheduledAccrualDigestManager(ScheduledAccrualDigestStore store, Clock clock) {
        return new ScheduledAccrualDigestManager(
                store,
                ScheduledAccrualDigestRules.defaultScheduledAccrualDigestValidator(),
                clock,
                new ArrayList<>(),
                ScheduledAccrualDigestEngines.defaultScheduledAccrualDigestEngine());
    }
}
