package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultReconciliationDigestEngines {
    private DefaultReconciliationDigestEngines() {}

    public static DefaultReconciliationDigestEngine defaultDefaultReconciliationDigestEngine(Registry flags) {
        return new DefaultReconciliationDigestEngine(
                new ArrayList<>(List.of(
                        new FlaggedDefaultReconciliationDigestAdjuster(flags, "default-reconciliation-digest-seasonal", -3.5),
                        new MinimumDefaultReconciliationDigestAdjuster(16.1),
                        new RoundingDefaultReconciliationDigestAdjuster(0.1),
                        new PercentDefaultReconciliationDigestAdjuster(-19.7))),
                new ArrayList<>(),
                1.2,
                58317.2);
    }
}
