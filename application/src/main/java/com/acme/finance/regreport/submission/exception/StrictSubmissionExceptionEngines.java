package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictSubmissionExceptionEngines {
    private StrictSubmissionExceptionEngines() {}

    public static StrictSubmissionExceptionEngine defaultStrictSubmissionExceptionEngine(Registry flags) {
        return new StrictSubmissionExceptionEngine(
                new ArrayList<>(List.of(
                        new CapStrictSubmissionExceptionAdjuster(28911.0),
                        new FlaggedStrictSubmissionExceptionAdjuster(flags, "strict-submission-exception-lenient", 8.9),
                        new PercentStrictSubmissionExceptionAdjuster(1.8))),
                new ArrayList<>(),
                2.3,
                45206.6);
    }
}
