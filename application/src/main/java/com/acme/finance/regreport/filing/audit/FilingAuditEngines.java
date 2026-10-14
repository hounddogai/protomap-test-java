package com.acme.finance.regreport.filing.audit;

import java.util.ArrayList;
import java.util.List;

public final class FilingAuditEngines {
    private FilingAuditEngines() {}

    public static FilingAuditEngine defaultFilingAuditEngine() {
        return new FilingAuditEngine(
                new ArrayList<>(List.of(
                        new CapFilingAuditAdjuster(44042.0),
                        new RoundingFilingAuditAdjuster(5.0),
                        new FilingAuditDurationMinutesOffsetAdjuster(1.71),
                        new MinimumFilingAuditAdjuster(47.2))),
                new ArrayList<>(),
                3.5,
                27423.3);
    }
}
