package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryProvisionSegmentWorkflows {
    private PrimaryProvisionSegmentWorkflows() {}

    public static PrimaryProvisionSegmentWorkflow newPrimaryProvisionSegmentWorkflow(PrimaryProvisionSegmentStore store, Clock clock, Registry flags) {
        return new PrimaryProvisionSegmentWorkflow(
                store,
                PrimaryProvisionSegmentRules.defaultPrimaryProvisionSegmentValidator(),
                clock,
                new ArrayList<>(),
                PrimaryProvisionSegmentEngines.defaultPrimaryProvisionSegmentEngine(flags));
    }
}
