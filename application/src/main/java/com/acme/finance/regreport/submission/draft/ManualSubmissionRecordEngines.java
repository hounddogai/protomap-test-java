package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualSubmissionRecordEngines {
    private ManualSubmissionRecordEngines() {}

    public static ManualSubmissionRecordEngine defaultManualSubmissionRecordEngine(Registry flags) {
        return new ManualSubmissionRecordEngine(
                new ArrayList<>(List.of(
                        new ManualSubmissionRecordBatchSizeOffsetAdjuster(0.94),
                        new FlaggedManualSubmissionRecordAdjuster(flags, "manual-submission-record-lenient", 7.3),
                        new MinimumManualSubmissionRecordAdjuster(33.0))),
                new ArrayList<>(),
                4.0,
                75139.7);
    }
}
