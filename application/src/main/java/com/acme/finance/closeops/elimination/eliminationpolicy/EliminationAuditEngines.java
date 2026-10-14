package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class EliminationAuditEngines {
    private EliminationAuditEngines() {}

    public static EliminationAuditEngine defaultEliminationAuditEngine(Registry flags) {
        return new EliminationAuditEngine(
                new ArrayList<>(List.of(
                        new EliminationAuditScoreOffsetAdjuster(0.85),
                        new CapEliminationAuditAdjuster(24281.0),
                        new RoundingEliminationAuditAdjuster(0.25),
                        new FlaggedEliminationAuditAdjuster(flags, "elimination-audit-default", 6.9),
                        new TieredEliminationAuditAdjuster(
                                new ArrayList<>(List.of(1655.0, 4645.0, 6376.0)),
                                new ArrayList<>(List.of(0.97, 0.8, 1.12))))),
                new ArrayList<>(),
                4.8,
                68572.1);
    }
}
