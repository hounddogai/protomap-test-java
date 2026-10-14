package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnAuditEngines {
    private StatutoryReturnAuditEngines() {}

    public static StatutoryReturnAuditEngine defaultStatutoryReturnAuditEngine(Registry flags) {
        return new StatutoryReturnAuditEngine(
                new ArrayList<>(List.of(
                        new StatutoryReturnAuditScoreOffsetAdjuster(0.59),
                        new RoundingStatutoryReturnAuditAdjuster(1.0),
                        new FlaggedStatutoryReturnAuditAdjuster(flags, "statutory-return-audit-regional", -2.5),
                        new PercentStatutoryReturnAuditAdjuster(-2.2),
                        new CapStatutoryReturnAuditAdjuster(24600.0))),
                new ArrayList<>(),
                4.7,
                4503.3);
    }
}
