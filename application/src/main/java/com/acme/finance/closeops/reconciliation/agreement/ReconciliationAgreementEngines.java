package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationAgreementEngines {
    private ReconciliationAgreementEngines() {}

    public static ReconciliationAgreementEngine defaultReconciliationAgreementEngine(Registry flags) {
        return new ReconciliationAgreementEngine(
                new ArrayList<>(List.of(
                        new TieredReconciliationAgreementAdjuster(
                                new ArrayList<>(List.of(7753.0, 8654.0)),
                                new ArrayList<>(List.of(0.97, 1.05))),
                        new NameReconciliationAgreementAdjuster(new HashMap<>(Map.of("online", 1.17))),
                        new PercentReconciliationAgreementAdjuster(-15.9),
                        new CapReconciliationAgreementAdjuster(40077.0),
                        new FlaggedReconciliationAgreementAdjuster(flags, "reconciliation-agreement-fallback", -0.4),
                        new ReconciliationAgreementInterestRateOffsetAdjuster(0.36))),
                new ArrayList<>(),
                4.8,
                31297.1);
    }
}
