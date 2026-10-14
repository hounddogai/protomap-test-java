package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ManualSubmissionRecordWorkflows {
    private ManualSubmissionRecordWorkflows() {}

    public static ManualSubmissionRecordCoordinator newManualSubmissionRecordCoordinator(ManualSubmissionRecordStore store, Clock clock, Registry flags) {
        return new ManualSubmissionRecordCoordinator(
                store,
                ManualSubmissionRecordRules.defaultManualSubmissionRecordValidator(),
                clock,
                new ArrayList<>(),
                ManualSubmissionRecordEngines.defaultManualSubmissionRecordEngine(flags));
    }
}
