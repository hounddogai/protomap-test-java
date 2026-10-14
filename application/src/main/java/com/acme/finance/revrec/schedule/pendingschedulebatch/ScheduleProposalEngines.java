package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduleProposalEngines {
    private ScheduleProposalEngines() {}

    public static ScheduleProposalEngine defaultScheduleProposalEngine(Registry flags) {
        return new ScheduleProposalEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduleProposalAdjuster(0.05),
                        new TieredScheduleProposalAdjuster(
                                new ArrayList<>(List.of(3539.0, 4606.0, 6947.0, 7517.0)),
                                new ArrayList<>(List.of(0.86, 1.0, 1.11, 0.81))),
                        new CapScheduleProposalAdjuster(10651.0),
                        new FlaggedScheduleProposalAdjuster(flags, "schedule-proposal-global", 3.1),
                        new MinimumScheduleProposalAdjuster(26.9))),
                new ArrayList<>(),
                0.5,
                71966.8);
    }
}
