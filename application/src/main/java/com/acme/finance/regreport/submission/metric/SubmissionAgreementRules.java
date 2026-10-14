package com.acme.finance.regreport.submission.metric;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionAgreementRules {
    private SubmissionAgreementRules() {}

    public static SubmissionAgreementValidator defaultSubmissionAgreementValidator() {
        return new SubmissionAgreementValidator(
                new ArrayList<>(List.of(
                        new SubmissionAgreementAllowedLocaleRule(new ArrayList<>(List.of("adaptive"))),
                        new SubmissionAgreementRequiredCodeRule("submission agreement needs this field"),
                        new SubmissionAgreementCodePrefixRule("ACM"),
                        new SubmissionAgreementTitleLengthRule(80),
                        new SubmissionAgreementRequiredExternalRefRule("submission agreement needs an entry"),
                        new SubmissionAgreementCodeLengthRule(86400))));
    }
}
