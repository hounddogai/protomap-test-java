package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientReconciliationPreferenceEngines {
    private LenientReconciliationPreferenceEngines() {}

    public static LenientReconciliationPreferenceEngine defaultLenientReconciliationPreferenceEngine(Registry flags) {
        return new LenientReconciliationPreferenceEngine(
                new ArrayList<>(List.of(
                        new CapLenientReconciliationPreferenceAdjuster(7782.0),
                        new PercentLenientReconciliationPreferenceAdjuster(-24.4),
                        new NameLenientReconciliationPreferenceAdjuster(new HashMap<>(Map.of("west", 1.28))),
                        new FlaggedLenientReconciliationPreferenceAdjuster(
                                flags,
                                "lenient-reconciliation-preference-fallback",
                                -8.2),
                        new MinimumLenientReconciliationPreferenceAdjuster(26.5),
                        new TieredLenientReconciliationPreferenceAdjuster(
                                new ArrayList<>(List.of(294.0, 4838.0, 4995.0)),
                                new ArrayList<>(List.of(1.0, 1.09, 0.99))))),
                new ArrayList<>(),
                4.3,
                57828.4);
    }
}
