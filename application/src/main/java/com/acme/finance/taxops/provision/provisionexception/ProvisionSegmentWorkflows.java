package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ProvisionSegmentWorkflows {
    private ProvisionSegmentWorkflows() {}

    public static ProvisionSegmentManager newProvisionSegmentManager(ProvisionSegmentStore store, Clock clock, Registry flags) {
        return new ProvisionSegmentManager(
                store,
                ProvisionSegmentRules.defaultProvisionSegmentValidator(),
                clock,
                new ArrayList<>(),
                ProvisionSegmentEngines.defaultProvisionSegmentEngine(flags));
    }
}
