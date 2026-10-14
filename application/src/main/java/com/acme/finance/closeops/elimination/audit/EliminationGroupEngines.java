package com.acme.finance.closeops.elimination.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class EliminationGroupEngines {
    private EliminationGroupEngines() {}

    public static EliminationGroupEngine defaultEliminationGroupEngine(Registry flags) {
        return new EliminationGroupEngine(
                new ArrayList<>(List.of(
                        new TieredEliminationGroupAdjuster(
                                new ArrayList<>(List.of(3787.0, 8410.0, 9113.0)),
                                new ArrayList<>(List.of(1.13, 0.9, 1.02))),
                        new FlaggedEliminationGroupAdjuster(flags, "elimination-group-global", 5.3),
                        new MinimumEliminationGroupAdjuster(11.1),
                        new EliminationGroupApprovalLimitOffsetAdjuster(0.05),
                        new PercentEliminationGroupAdjuster(19.8),
                        new RoundingEliminationGroupAdjuster(0.5))),
                new ArrayList<>(),
                0.3,
                4661.6);
    }
}
