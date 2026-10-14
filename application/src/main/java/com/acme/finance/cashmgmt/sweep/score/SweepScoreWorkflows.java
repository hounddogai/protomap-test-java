package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SweepScoreWorkflows {
    private SweepScoreWorkflows() {}

    public static SweepScoreDesk newSweepScoreDesk(SweepScoreStore store, Clock clock) {
        return new SweepScoreDesk(
                store,
                SweepScoreRules.defaultSweepScoreValidator(),
                clock,
                new ArrayList<>(),
                SweepScoreEngines.defaultSweepScoreEngine());
    }
}
