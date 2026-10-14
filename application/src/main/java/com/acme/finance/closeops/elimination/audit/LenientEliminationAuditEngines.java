package com.acme.finance.closeops.elimination.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientEliminationAuditEngines {
    private LenientEliminationAuditEngines() {}

    public static LenientEliminationAuditEngine defaultLenientEliminationAuditEngine() {
        return new LenientEliminationAuditEngine(
                new ArrayList<>(List.of(
                        new CapLenientEliminationAuditAdjuster(17114.0),
                        new PercentLenientEliminationAuditAdjuster(-13.0),
                        new RoundingLenientEliminationAuditAdjuster(0.1),
                        new TieredLenientEliminationAuditAdjuster(
                                new ArrayList<>(List.of(1228.0, 1387.0, 5940.0)),
                                new ArrayList<>(List.of(0.99, 0.95, 1.17))),
                        new NameLenientEliminationAuditAdjuster(new HashMap<>(Map.of("online", 0.94, "south", 1.26))))),
                new ArrayList<>(),
                3.0,
                52152.0);
    }
}
