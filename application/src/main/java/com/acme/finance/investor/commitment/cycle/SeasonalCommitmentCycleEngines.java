package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalCommitmentCycleEngines {
    private SeasonalCommitmentCycleEngines() {}

    public static SeasonalCommitmentCycleEngine defaultSeasonalCommitmentCycleEngine(Registry flags) {
        return new SeasonalCommitmentCycleEngine(
                new ArrayList<>(List.of(
                        new PercentSeasonalCommitmentCycleAdjuster(-17.8),
                        new CapSeasonalCommitmentCycleAdjuster(20681.0),
                        new MinimumSeasonalCommitmentCycleAdjuster(8.6),
                        new RoundingSeasonalCommitmentCycleAdjuster(0.5),
                        new FlaggedSeasonalCommitmentCycleAdjuster(flags, "seasonal-commitment-cycle-primary", -2.0))),
                new ArrayList<>(),
                2.0,
                76328.8);
    }
}
