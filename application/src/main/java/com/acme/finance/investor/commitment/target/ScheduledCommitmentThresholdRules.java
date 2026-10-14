package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledCommitmentThresholdRules {
    private ScheduledCommitmentThresholdRules() {}

    public static ScheduledCommitmentThresholdValidator defaultScheduledCommitmentThresholdValidator() {
        return new ScheduledCommitmentThresholdValidator(
                new ArrayList<>(List.of(
                        new ScheduledCommitmentThresholdWindowDaysRangeRule(16, 80),
                        new ScheduledCommitmentThresholdGraceDaysRangeRule(32, 255),
                        new ScheduledCommitmentThresholdRequiredLabelRule("scheduled commitment threshold needs an entry"),
                        new ScheduledCommitmentThresholdTimezoneLengthRule(255),
                        new ScheduledCommitmentThresholdCodeLengthRule(32),
                        new ScheduledCommitmentThresholdRequiredTimezoneRule("scheduled commitment threshold needs a value"))));
    }
}
