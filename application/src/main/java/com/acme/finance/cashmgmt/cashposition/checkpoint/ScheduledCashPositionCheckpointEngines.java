package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledCashPositionCheckpointEngines {
    private ScheduledCashPositionCheckpointEngines() {}

    public static ScheduledCashPositionCheckpointEngine defaultScheduledCashPositionCheckpointEngine(Registry flags) {
        return new ScheduledCashPositionCheckpointEngine(
                new ArrayList<>(List.of(
                        new CapScheduledCashPositionCheckpointAdjuster(9943.0),
                        new FlaggedScheduledCashPositionCheckpointAdjuster(
                                flags,
                                "scheduled-cash-position-checkpoint-pending",
                                9.1),
                        new RoundingScheduledCashPositionCheckpointAdjuster(0.25),
                        new PercentScheduledCashPositionCheckpointAdjuster(17.0))),
                new ArrayList<>(),
                3.4,
                30534.7);
    }
}
