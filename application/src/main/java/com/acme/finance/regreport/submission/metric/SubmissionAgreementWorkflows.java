package com.acme.finance.regreport.submission.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SubmissionAgreementWorkflows {
    private SubmissionAgreementWorkflows() {}

    public static SubmissionAgreementDesk newSubmissionAgreementDesk(SubmissionAgreementStore store, Clock clock) {
        return new SubmissionAgreementDesk(
                store,
                SubmissionAgreementRules.defaultSubmissionAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
