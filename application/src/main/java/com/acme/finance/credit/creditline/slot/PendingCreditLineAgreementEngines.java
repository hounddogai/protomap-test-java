package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.List;

public final class PendingCreditLineAgreementEngines {
    private PendingCreditLineAgreementEngines() {}

    public static PendingCreditLineAgreementEngine defaultPendingCreditLineAgreementEngine() {
        return new PendingCreditLineAgreementEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingCreditLineAgreementAdjuster(0.25),
                        new TieredPendingCreditLineAgreementAdjuster(
                                new ArrayList<>(List.of(1535.0, 5058.0, 5162.0, 6883.0)),
                                new ArrayList<>(List.of(0.94, 1.19, 0.86, 1.04))),
                        new CapPendingCreditLineAgreementAdjuster(12495.0),
                        new PercentPendingCreditLineAgreementAdjuster(14.3))),
                new ArrayList<>(),
                1.4,
                88057.0);
    }
}
