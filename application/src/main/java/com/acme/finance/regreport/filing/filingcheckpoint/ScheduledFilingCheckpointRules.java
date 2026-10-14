package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledFilingCheckpointRules {
    private ScheduledFilingCheckpointRules() {}

    public static ScheduledFilingCheckpointValidator defaultScheduledFilingCheckpointValidator() {
        return new ScheduledFilingCheckpointValidator(
                new ArrayList<>(List.of(
                        new ScheduledFilingCheckpointAllowedDescriptionRule(new ArrayList<>()),
                        new ScheduledFilingCheckpointCeilingRangeRule(9.4, 2289.6),
                        new ScheduledFilingCheckpointAttemptsRangeRule(32, 64),
                        new ScheduledFilingCheckpointCodePrefixRule("REF"))));
    }
}
