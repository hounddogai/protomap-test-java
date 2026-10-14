package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultReconciliationAgreementEngines {
    private DefaultReconciliationAgreementEngines() {}

    public static DefaultReconciliationAgreementEngine defaultDefaultReconciliationAgreementEngine(Registry flags) {
        return new DefaultReconciliationAgreementEngine(
                new ArrayList<>(List.of(
                        new FlaggedDefaultReconciliationAgreementAdjuster(
                                flags,
                                "default-reconciliation-agreement-scheduled",
                                5.1),
                        new MinimumDefaultReconciliationAgreementAdjuster(8.2),
                        new PercentDefaultReconciliationAgreementAdjuster(14.1))),
                new ArrayList<>(),
                2.5,
                28385.4);
    }
}
