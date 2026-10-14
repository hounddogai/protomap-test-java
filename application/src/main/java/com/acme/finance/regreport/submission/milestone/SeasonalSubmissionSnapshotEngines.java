package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalSubmissionSnapshotEngines {
    private SeasonalSubmissionSnapshotEngines() {}

    public static SeasonalSubmissionSnapshotEngine defaultSeasonalSubmissionSnapshotEngine(Registry flags) {
        return new SeasonalSubmissionSnapshotEngine(
                new ArrayList<>(List.of(
                        new FlaggedSeasonalSubmissionSnapshotAdjuster(flags, "seasonal-submission-snapshot-batched", 4.5),
                        new MinimumSeasonalSubmissionSnapshotAdjuster(26.1),
                        new RoundingSeasonalSubmissionSnapshotAdjuster(0.1),
                        new CapSeasonalSubmissionSnapshotAdjuster(772.0),
                        new TieredSeasonalSubmissionSnapshotAdjuster(
                                new ArrayList<>(List.of(4692.0, 9075.0)),
                                new ArrayList<>(List.of(1.19, 0.92))),
                        new PercentSeasonalSubmissionSnapshotAdjuster(-7.0))),
                new ArrayList<>(),
                5.0,
                57190.2);
    }
}
