package com.acme.finance.leasing.lease.leasepreference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingLeasePreferenceWorkflows {
    private RollingLeasePreferenceWorkflows() {}

    public static RollingLeasePreferenceService newRollingLeasePreferenceService(RollingLeasePreferenceStore store, Clock clock, Registry flags) {
        return new RollingLeasePreferenceService(
                store,
                RollingLeasePreferenceRules.defaultRollingLeasePreferenceValidator(),
                clock,
                new ArrayList<>(),
                RollingLeasePreferenceEngines.defaultRollingLeasePreferenceEngine(flags));
    }
}
