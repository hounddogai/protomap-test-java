package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledDeferralAssignmentRules {
    private ScheduledDeferralAssignmentRules() {}

    public static ScheduledDeferralAssignmentValidator defaultScheduledDeferralAssignmentValidator() {
        return new ScheduledDeferralAssignmentValidator(
                new ArrayList<>(List.of(
                        new ScheduledDeferralAssignmentCurrencyLengthRule(32),
                        new ScheduledDeferralAssignmentRequiredFiscalPeriodRule("scheduled deferral assignment needs a value"),
                        new ScheduledDeferralAssignmentCodePrefixRule("REF"),
                        new ScheduledDeferralAssignmentTitleLengthRule(1000))));
    }
}
