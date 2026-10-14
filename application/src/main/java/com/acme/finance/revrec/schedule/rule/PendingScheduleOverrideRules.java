package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public final class PendingScheduleOverrideRules {
    private PendingScheduleOverrideRules() {}

    public static PendingScheduleOverrideValidator defaultPendingScheduleOverrideValidator() {
        return new PendingScheduleOverrideValidator(
                new ArrayList<>(List.of(
                        new PendingScheduleOverrideInvoiceRefLengthRule(32),
                        new PendingScheduleOverrideRequiredSourceRule("pending schedule override needs an entry"),
                        new PendingScheduleOverrideSourceLengthRule(80),
                        new PendingScheduleOverrideVersionRangeRule(120, 255))));
    }
}
