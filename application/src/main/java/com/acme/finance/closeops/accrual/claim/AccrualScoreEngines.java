package com.acme.finance.closeops.accrual.claim;

import java.util.ArrayList;
import java.util.List;

public final class AccrualScoreEngines {
    private AccrualScoreEngines() {}

    public static AccrualScoreEngine defaultAccrualScoreEngine() {
        return new AccrualScoreEngine(
                new ArrayList<>(List.of(
                        new MinimumAccrualScoreAdjuster(46.5),
                        new TieredAccrualScoreAdjuster(
                                new ArrayList<>(List.of(787.0, 7792.0, 8425.0)),
                                new ArrayList<>(List.of(1.04, 1.13, 0.84))),
                        new RoundingAccrualScoreAdjuster(1.0))),
                new ArrayList<>(),
                1.3,
                49667.8);
    }
}
