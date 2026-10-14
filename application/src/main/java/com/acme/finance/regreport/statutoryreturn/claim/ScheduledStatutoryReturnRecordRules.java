package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledStatutoryReturnRecordRules {
    private ScheduledStatutoryReturnRecordRules() {}

    public static ScheduledStatutoryReturnRecordValidator defaultScheduledStatutoryReturnRecordValidator() {
        return new ScheduledStatutoryReturnRecordValidator(
                new ArrayList<>(List.of(
                        new ScheduledStatutoryReturnRecordStartsAtRangeRule(32, 3600),
                        new ScheduledStatutoryReturnRecordRequiredTitleRule(
                                "scheduled statutory return record needs this field"),
                        new ScheduledStatutoryReturnRecordTitleLengthRule(16),
                        new ScheduledStatutoryReturnRecordBudgetRangeRule(0.1, 596.1),
                        new ScheduledStatutoryReturnRecordRequiredCodeRule("scheduled statutory return record needs an entry"))));
    }
}
