package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveSubmissionWindowRules {
    private AdaptiveSubmissionWindowRules() {}

    public static AdaptiveSubmissionWindowValidator defaultAdaptiveSubmissionWindowValidator() {
        return new AdaptiveSubmissionWindowValidator(
                new ArrayList<>(List.of(
                        new AdaptiveSubmissionWindowAllowedLedgerCodeRule(new ArrayList<>()),
                        new AdaptiveSubmissionWindowCodePrefixRule("Q"),
                        new AdaptiveSubmissionWindowRequiredReviewerRule("adaptive submission window needs a value"))));
    }
}
