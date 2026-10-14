package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;

public final class TieredCovenantClaimEngines {
    private TieredCovenantClaimEngines() {}

    public static TieredCovenantClaimEngine defaultTieredCovenantClaimEngine() {
        return new TieredCovenantClaimEngine(
                new ArrayList<>(List.of(
                        new RoundingTieredCovenantClaimAdjuster(0.1),
                        new TieredTieredCovenantClaimAdjuster(
                                new ArrayList<>(List.of(3374.0, 4164.0, 5787.0, 7717.0)),
                                new ArrayList<>(List.of(1.07, 0.87, 1.14, 0.85))),
                        new PercentTieredCovenantClaimAdjuster(-3.9),
                        new MinimumTieredCovenantClaimAdjuster(43.2))),
                new ArrayList<>(),
                3.6,
                16588.9);
    }
}
