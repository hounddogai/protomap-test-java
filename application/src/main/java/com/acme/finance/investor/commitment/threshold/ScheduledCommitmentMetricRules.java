package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledCommitmentMetricRules {
    private ScheduledCommitmentMetricRules() {}

    public static ScheduledCommitmentMetricValidator defaultScheduledCommitmentMetricValidator() {
        return new ScheduledCommitmentMetricValidator(
                new ArrayList<>(List.of(
                        new ScheduledCommitmentMetricNotesLengthRule(255),
                        new ScheduledCommitmentMetricCodeLengthRule(16),
                        new ScheduledCommitmentMetricRequiredSummaryRule("scheduled commitment metric needs this field"),
                        new ScheduledCommitmentMetricCodePrefixRule("Q"),
                        new ScheduledCommitmentMetricRequiredNotesRule("scheduled commitment metric needs an entry"),
                        new ScheduledCommitmentMetricAllowedCodeRule(new ArrayList<>()))));
    }
}
