package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SubmissionAuditWorkflows {
    private SubmissionAuditWorkflows() {}

    public static SubmissionAuditManager newSubmissionAuditManager(SubmissionAuditStore store, Clock clock, Registry flags) {
        return new SubmissionAuditManager(
                store,
                SubmissionAuditRules.defaultSubmissionAuditValidator(),
                clock,
                new ArrayList<>(),
                SubmissionAuditEngines.defaultSubmissionAuditEngine(flags));
    }
}
