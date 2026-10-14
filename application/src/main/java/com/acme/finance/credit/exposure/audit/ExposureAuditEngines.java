package com.acme.finance.credit.exposure.audit;

import java.util.ArrayList;
import java.util.List;

public final class ExposureAuditEngines {
    private ExposureAuditEngines() {}

    public static ExposureAuditEngine defaultExposureAuditEngine() {
        return new ExposureAuditEngine(
                new ArrayList<>(List.of(
                        new PercentExposureAuditAdjuster(-20.5),
                        new ExposureAuditRateOffsetAdjuster(1.06),
                        new TieredExposureAuditAdjuster(
                                new ArrayList<>(List.of(1250.0, 3132.0, 7059.0, 8930.0)),
                                new ArrayList<>(List.of(1.06, 0.9, 1.09, 1.09))),
                        new MinimumExposureAuditAdjuster(27.4),
                        new CapExposureAuditAdjuster(20933.0),
                        new RoundingExposureAuditAdjuster(0.25))),
                new ArrayList<>(),
                1.7,
                44040.2);
    }
}
