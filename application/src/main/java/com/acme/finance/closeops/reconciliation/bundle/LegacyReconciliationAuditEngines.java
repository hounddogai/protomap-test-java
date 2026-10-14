package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyReconciliationAuditEngines {
    private LegacyReconciliationAuditEngines() {}

    public static LegacyReconciliationAuditEngine defaultLegacyReconciliationAuditEngine(Registry flags) {
        return new LegacyReconciliationAuditEngine(
                new ArrayList<>(List.of(
                        new CapLegacyReconciliationAuditAdjuster(48033.0),
                        new ChannelLegacyReconciliationAuditAdjuster(new HashMap<>(Map.of("central", 0.75))),
                        new FlaggedLegacyReconciliationAuditAdjuster(flags, "legacy-reconciliation-audit-manual", 3.6),
                        new RoundingLegacyReconciliationAuditAdjuster(0.25))),
                new ArrayList<>(),
                0.6,
                58536.8);
    }
}
