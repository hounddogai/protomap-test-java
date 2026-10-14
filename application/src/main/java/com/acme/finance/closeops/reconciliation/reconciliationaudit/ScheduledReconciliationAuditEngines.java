package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledReconciliationAuditEngines {
    private ScheduledReconciliationAuditEngines() {}

    public static ScheduledReconciliationAuditEngine defaultScheduledReconciliationAuditEngine(Registry flags) {
        return new ScheduledReconciliationAuditEngine(
                new ArrayList<>(List.of(
                        new TieredScheduledReconciliationAuditAdjuster(
                                new ArrayList<>(List.of(66.0, 4670.0, 4816.0)),
                                new ArrayList<>(List.of(0.87, 0.87, 0.95))),
                        new NameScheduledReconciliationAuditAdjuster(new HashMap<>(Map.of("central", 1.0, "south", 1.32))),
                        new FlaggedScheduledReconciliationAuditAdjuster(flags, "scheduled-reconciliation-audit-adaptive", -9.0))),
                new ArrayList<>(),
                1.0,
                91916.2);
    }
}
