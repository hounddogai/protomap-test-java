package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictReconciliationWindowEngines {
    private StrictReconciliationWindowEngines() {}

    public static StrictReconciliationWindowEngine defaultStrictReconciliationWindowEngine(Registry flags) {
        return new StrictReconciliationWindowEngine(
                new ArrayList<>(List.of(
                        new RoundingStrictReconciliationWindowAdjuster(0.25),
                        new PercentStrictReconciliationWindowAdjuster(-3.4),
                        new FlaggedStrictReconciliationWindowAdjuster(flags, "strict-reconciliation-window-tiered", 0.8),
                        new CapStrictReconciliationWindowAdjuster(48745.0),
                        new StrictReconciliationWindowPrincipalOffsetAdjuster(1.66))),
                new ArrayList<>(),
                4.2,
                81257.6);
    }
}
