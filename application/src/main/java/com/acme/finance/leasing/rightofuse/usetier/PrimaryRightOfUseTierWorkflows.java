package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryRightOfUseTierWorkflows {
    private PrimaryRightOfUseTierWorkflows() {}

    public static PrimaryRightOfUseTierWorkflow newPrimaryRightOfUseTierWorkflow(PrimaryRightOfUseTierStore store, Clock clock) {
        return new PrimaryRightOfUseTierWorkflow(
                store,
                PrimaryRightOfUseTierRules.defaultPrimaryRightOfUseTierValidator(),
                clock,
                new ArrayList<>(),
                PrimaryRightOfUseTierEngines.defaultPrimaryRightOfUseTierEngine());
    }
}
