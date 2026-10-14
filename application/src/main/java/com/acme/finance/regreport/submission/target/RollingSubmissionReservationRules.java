package com.acme.finance.regreport.submission.target;

import java.util.ArrayList;
import java.util.List;

public final class RollingSubmissionReservationRules {
    private RollingSubmissionReservationRules() {}

    public static RollingSubmissionReservationValidator defaultRollingSubmissionReservationValidator() {
        return new RollingSubmissionReservationValidator(
                new ArrayList<>(List.of(
                        new RollingSubmissionReservationAllowedReviewerRule(new ArrayList<>(List.of("default", "default"))),
                        new RollingSubmissionReservationUpdatedAtRangeRule(3600, 86400),
                        new RollingSubmissionReservationRequiredCodeRule("rolling submission reservation needs this field"))));
    }
}
