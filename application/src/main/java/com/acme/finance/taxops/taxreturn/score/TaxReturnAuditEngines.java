package com.acme.finance.taxops.taxreturn.score;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnAuditEngines {
    private TaxReturnAuditEngines() {}

    public static TaxReturnAuditEngine defaultTaxReturnAuditEngine() {
        return new TaxReturnAuditEngine(
                new ArrayList<>(List.of(
                        new TaxReturnAuditInterestRateOffsetAdjuster(0.3),
                        new MinimumTaxReturnAuditAdjuster(4.5),
                        new TieredTaxReturnAuditAdjuster(
                                new ArrayList<>(List.of(1808.0, 3307.0)),
                                new ArrayList<>(List.of(0.83, 0.96))),
                        new CapTaxReturnAuditAdjuster(22402.0))),
                new ArrayList<>(),
                2.5,
                74206.3);
    }
}
