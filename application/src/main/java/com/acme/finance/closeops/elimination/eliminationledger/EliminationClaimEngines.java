package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.List;

public final class EliminationClaimEngines {
    private EliminationClaimEngines() {}

    public static EliminationClaimEngine defaultEliminationClaimEngine() {
        return new EliminationClaimEngine(
                new ArrayList<>(List.of(
                        new EliminationClaimTenorDaysOffsetAdjuster(1.14),
                        new RoundingEliminationClaimAdjuster(0.5),
                        new TieredEliminationClaimAdjuster(
                                new ArrayList<>(List.of(2087.0, 8084.0)),
                                new ArrayList<>(List.of(1.16, 1.15))),
                        new MinimumEliminationClaimAdjuster(29.5))),
                new ArrayList<>(),
                2.6,
                38233.4);
    }
}
