package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackReconciliationDraftEngines {
    private FallbackReconciliationDraftEngines() {}

    public static FallbackReconciliationDraftEngine defaultFallbackReconciliationDraftEngine(Registry flags) {
        return new FallbackReconciliationDraftEngine(
                new ArrayList<>(List.of(
                        new FallbackReconciliationDraftWindowDaysOffsetAdjuster(0.1),
                        new MinimumFallbackReconciliationDraftAdjuster(39.8),
                        new CountryFallbackReconciliationDraftAdjuster(
                                new HashMap<>(Map.of("north", 0.73, "west", 0.79, "retail", 0.72))),
                        new CapFallbackReconciliationDraftAdjuster(34999.0),
                        new FlaggedFallbackReconciliationDraftAdjuster(flags, "fallback-reconciliation-draft-pending", -6.2),
                        new PercentFallbackReconciliationDraftAdjuster(-18.7))),
                new ArrayList<>(),
                3.7,
                96863.7);
    }
}
