package com.acme.finance.regreport.submission.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalSubmissionBatchEngines {
    private SeasonalSubmissionBatchEngines() {}

    public static SeasonalSubmissionBatchEngine defaultSeasonalSubmissionBatchEngine(Registry flags) {
        return new SeasonalSubmissionBatchEngine(
                new ArrayList<>(List.of(
                        new FlaggedSeasonalSubmissionBatchAdjuster(flags, "seasonal-submission-batch-adaptive", 8.2),
                        new TitleSeasonalSubmissionBatchAdjuster(
                                new HashMap<>(Map.of("online", 1.38, "central", 1.24, "retail", 0.87))),
                        new MinimumSeasonalSubmissionBatchAdjuster(22.3),
                        new SeasonalSubmissionBatchTenorDaysOffsetAdjuster(0.21),
                        new RoundingSeasonalSubmissionBatchAdjuster(5.0))),
                new ArrayList<>(),
                5.0,
                35297.3);
    }
}
