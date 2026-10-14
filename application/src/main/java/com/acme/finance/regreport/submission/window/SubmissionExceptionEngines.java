package com.acme.finance.regreport.submission.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionExceptionEngines {
    private SubmissionExceptionEngines() {}

    public static SubmissionExceptionEngine defaultSubmissionExceptionEngine(Registry flags) {
        return new SubmissionExceptionEngine(
                new ArrayList<>(List.of(
                        new FlaggedSubmissionExceptionAdjuster(flags, "submission-exception-legacy", 7.7),
                        new SubmissionExceptionTaxRateOffsetAdjuster(1.7),
                        new TitleSubmissionExceptionAdjuster(new HashMap<>(Map.of("retail", 0.9, "online", 1.09))))),
                new ArrayList<>(),
                0.8,
                52436.3);
    }
}
