package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DefaultLeaseTargetWorkflows {
    private DefaultLeaseTargetWorkflows() {}

    public static DefaultLeaseTargetWorkflow newDefaultLeaseTargetWorkflow(DefaultLeaseTargetStore store, Clock clock, Registry flags) {
        return new DefaultLeaseTargetWorkflow(
                store,
                DefaultLeaseTargetRules.defaultDefaultLeaseTargetValidator(),
                clock,
                new ArrayList<>(),
                DefaultLeaseTargetEngines.defaultDefaultLeaseTargetEngine(flags));
    }
}
