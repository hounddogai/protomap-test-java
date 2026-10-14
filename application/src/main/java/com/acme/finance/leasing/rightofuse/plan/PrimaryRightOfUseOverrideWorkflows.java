package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryRightOfUseOverrideWorkflows {
    private PrimaryRightOfUseOverrideWorkflows() {}

    public static PrimaryRightOfUseOverrideWorkflow newPrimaryRightOfUseOverrideWorkflow(PrimaryRightOfUseOverrideStore store, Clock clock, Registry flags) {
        return new PrimaryRightOfUseOverrideWorkflow(
                store,
                PrimaryRightOfUseOverrideRules.defaultPrimaryRightOfUseOverrideValidator(),
                clock,
                new ArrayList<>(),
                PrimaryRightOfUseOverrideEngines.defaultPrimaryRightOfUseOverrideEngine(flags));
    }
}
