package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionReservationRules {
    private SubmissionReservationRules() {}

    public static SubmissionReservationValidator defaultSubmissionReservationValidator() {
        return new SubmissionReservationValidator(
                new ArrayList<>(List.of(
                        new SubmissionReservationContactEmailLengthRule(16),
                        new SubmissionReservationRequiredContactEmailRule("submission reservation needs a value"),
                        new SubmissionReservationRequiredNameRule("submission reservation needs an entry"),
                        new SubmissionReservationRequiredDescriptionRule("submission reservation needs an entry"))));
    }
}
