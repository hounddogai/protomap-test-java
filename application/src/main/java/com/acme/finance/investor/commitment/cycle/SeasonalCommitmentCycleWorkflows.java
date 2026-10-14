package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SeasonalCommitmentCycleWorkflows {
    private SeasonalCommitmentCycleWorkflows() {}

    public static SeasonalCommitmentCycleDesk newSeasonalCommitmentCycleDesk(SeasonalCommitmentCycleStore store, Clock clock, Registry flags) {
        return new SeasonalCommitmentCycleDesk(
                store,
                SeasonalCommitmentCycleRules.defaultSeasonalCommitmentCycleValidator(),
                clock,
                new ArrayList<>(),
                SeasonalCommitmentCycleEngines.defaultSeasonalCommitmentCycleEngine(flags));
    }
}
