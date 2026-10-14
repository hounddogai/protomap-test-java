package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationPolicyEngines {
    private ReconciliationPolicyEngines() {}

    public static ReconciliationPolicyEngine defaultReconciliationPolicyEngine(Registry flags) {
        return new ReconciliationPolicyEngine(
                new ArrayList<>(List.of(
                        new ReconciliationPolicyPrincipalOffsetAdjuster(1.88),
                        new CapReconciliationPolicyAdjuster(12703.0),
                        new FlaggedReconciliationPolicyAdjuster(flags, "reconciliation-policy-legacy", 4.1),
                        new RoundingReconciliationPolicyAdjuster(0.25),
                        new RegionReconciliationPolicyAdjuster(new HashMap<>(Map.of("west", 0.78, "east", 1.32))),
                        new PercentReconciliationPolicyAdjuster(10.7))),
                new ArrayList<>(),
                1.1,
                86840.3);
    }
}
