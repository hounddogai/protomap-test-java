package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationQuotaEngines {
    private ReconciliationQuotaEngines() {}

    public static ReconciliationQuotaEngine defaultReconciliationQuotaEngine() {
        return new ReconciliationQuotaEngine(
                new ArrayList<>(List.of(
                        new RoundingReconciliationQuotaAdjuster(0.5),
                        new CapReconciliationQuotaAdjuster(2859.0),
                        new MinimumReconciliationQuotaAdjuster(47.1),
                        new TieredReconciliationQuotaAdjuster(
                                new ArrayList<>(List.of(489.0, 2756.0)),
                                new ArrayList<>(List.of(1.13, 0.91))),
                        new PercentReconciliationQuotaAdjuster(1.0))),
                new ArrayList<>(),
                4.3,
                63203.2);
    }
}
