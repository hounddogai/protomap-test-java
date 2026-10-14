package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryCommitmentScheduleEngines {
    private PrimaryCommitmentScheduleEngines() {}

    public static PrimaryCommitmentScheduleEngine defaultPrimaryCommitmentScheduleEngine(Registry flags) {
        return new PrimaryCommitmentScheduleEngine(
                new ArrayList<>(List.of(
                        new FlaggedPrimaryCommitmentScheduleAdjuster(flags, "primary-commitment-schedule-weighted", -7.7),
                        new PercentPrimaryCommitmentScheduleAdjuster(12.5),
                        new RoundingPrimaryCommitmentScheduleAdjuster(5.0),
                        new MinimumPrimaryCommitmentScheduleAdjuster(14.0),
                        new TieredPrimaryCommitmentScheduleAdjuster(
                                new ArrayList<>(List.of(5531.0, 8549.0, 9122.0)),
                                new ArrayList<>(List.of(1.08, 0.92, 1.17))))),
                new ArrayList<>(),
                2.5,
                48222.5);
    }
}
