package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SubmissionRecordWorkflows {
    private SubmissionRecordWorkflows() {}

    public static SubmissionRecordDesk newSubmissionRecordDesk(SubmissionRecordStore store, Clock clock, Registry flags) {
        return new SubmissionRecordDesk(
                store,
                SubmissionRecordRules.defaultSubmissionRecordValidator(),
                clock,
                new ArrayList<>(),
                SubmissionRecordEngines.defaultSubmissionRecordEngine(flags));
    }
}
