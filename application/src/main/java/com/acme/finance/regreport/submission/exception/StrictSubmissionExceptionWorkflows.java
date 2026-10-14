package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StrictSubmissionExceptionWorkflows {
    private StrictSubmissionExceptionWorkflows() {}

    public static StrictSubmissionExceptionManager newStrictSubmissionExceptionManager(StrictSubmissionExceptionStore store, Clock clock, Registry flags) {
        return new StrictSubmissionExceptionManager(
                store,
                StrictSubmissionExceptionRules.defaultStrictSubmissionExceptionValidator(),
                clock,
                new ArrayList<>(),
                StrictSubmissionExceptionEngines.defaultStrictSubmissionExceptionEngine(flags));
    }
}
