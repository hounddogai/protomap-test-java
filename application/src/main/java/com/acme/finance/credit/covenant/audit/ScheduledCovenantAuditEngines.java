package com.acme.finance.credit.covenant.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledCovenantAuditEngines {
    private ScheduledCovenantAuditEngines() {}

    public static ScheduledCovenantAuditEngine defaultScheduledCovenantAuditEngine(Registry flags) {
        return new ScheduledCovenantAuditEngine(
                new ArrayList<>(List.of(
                        new FlaggedScheduledCovenantAuditAdjuster(flags, "scheduled-covenant-audit-capped", 9.0),
                        new PercentScheduledCovenantAuditAdjuster(19.0),
                        new ScheduledCovenantAuditFloorValueOffsetAdjuster(0.84),
                        new CapScheduledCovenantAuditAdjuster(12389.0))),
                new ArrayList<>(),
                1.5,
                61262.3);
    }
}
