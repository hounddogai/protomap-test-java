package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LeasePreferenceWorkflows {
    private LeasePreferenceWorkflows() {}

    public static LeasePreferenceService newLeasePreferenceService(LeasePreferenceStore store, Clock clock) {
        return new LeasePreferenceService(
                store,
                LeasePreferenceRules.defaultLeasePreferenceValidator(),
                clock,
                new ArrayList<>(),
                LeasePreferenceEngines.defaultLeasePreferenceEngine());
    }
}
