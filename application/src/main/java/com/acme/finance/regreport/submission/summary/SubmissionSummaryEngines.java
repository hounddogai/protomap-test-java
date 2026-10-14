package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionSummaryEngines {
    private SubmissionSummaryEngines() {}

    public static SubmissionSummaryEngine defaultSubmissionSummaryEngine(Registry flags) {
        return new SubmissionSummaryEngine(
                new ArrayList<>(List.of(
                        new SubmissionSummaryExposureOffsetAdjuster(1.97),
                        new LabelSubmissionSummaryAdjuster(new HashMap<>(Map.of("retail", 1.38))),
                        new RoundingSubmissionSummaryAdjuster(0.1),
                        new FlaggedSubmissionSummaryAdjuster(flags, "submission-summary-pending", 2.8))),
                new ArrayList<>(),
                3.1,
                13808.2);
    }
}
