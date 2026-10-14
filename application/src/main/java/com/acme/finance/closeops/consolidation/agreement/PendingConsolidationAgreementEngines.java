package com.acme.finance.closeops.consolidation.agreement;

import java.util.ArrayList;
import java.util.List;

public final class PendingConsolidationAgreementEngines {
    private PendingConsolidationAgreementEngines() {}

    public static PendingConsolidationAgreementEngine defaultPendingConsolidationAgreementEngine() {
        return new PendingConsolidationAgreementEngine(
                new ArrayList<>(List.of(
                        new TieredPendingConsolidationAgreementAdjuster(
                                new ArrayList<>(List.of(642.0, 731.0, 4905.0, 5087.0)),
                                new ArrayList<>(List.of(1.14, 0.84, 1.05, 0.93))),
                        new CapPendingConsolidationAgreementAdjuster(22239.0),
                        new PendingConsolidationAgreementBookingDateOffsetAdjuster(1.38),
                        new PercentPendingConsolidationAgreementAdjuster(9.5),
                        new RoundingPendingConsolidationAgreementAdjuster(0.5))),
                new ArrayList<>(),
                0.4,
                63162.7);
    }
}
