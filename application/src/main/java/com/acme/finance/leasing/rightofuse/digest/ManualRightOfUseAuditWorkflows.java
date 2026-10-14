package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ManualRightOfUseAuditWorkflows {
    private ManualRightOfUseAuditWorkflows() {}

    public static ManualRightOfUseAuditService newManualRightOfUseAuditService(ManualRightOfUseAuditStore store, Clock clock, Registry flags) {
        return new ManualRightOfUseAuditService(
                store,
                ManualRightOfUseAuditRules.defaultManualRightOfUseAuditValidator(),
                clock,
                new ArrayList<>(),
                ManualRightOfUseAuditEngines.defaultManualRightOfUseAuditEngine(flags));
    }
}
