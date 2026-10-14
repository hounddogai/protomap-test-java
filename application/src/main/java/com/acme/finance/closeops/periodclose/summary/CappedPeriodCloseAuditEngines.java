package com.acme.finance.closeops.periodclose.summary;

import java.util.ArrayList;
import java.util.List;

public final class CappedPeriodCloseAuditEngines {
    private CappedPeriodCloseAuditEngines() {}

    public static CappedPeriodCloseAuditEngine defaultCappedPeriodCloseAuditEngine() {
        return new CappedPeriodCloseAuditEngine(
                new ArrayList<>(List.of(
                        new RoundingCappedPeriodCloseAuditAdjuster(0.1),
                        new CappedPeriodCloseAuditMarginOffsetAdjuster(0.11),
                        new PercentCappedPeriodCloseAuditAdjuster(-8.2))),
                new ArrayList<>(),
                1.4,
                3547.6);
    }
}
