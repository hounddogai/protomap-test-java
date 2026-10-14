package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledAllocationProfileRules {
    private ScheduledAllocationProfileRules() {}

    public static ScheduledAllocationProfileValidator defaultScheduledAllocationProfileValidator() {
        return new ScheduledAllocationProfileValidator(
                new ArrayList<>(List.of(
                        new ScheduledAllocationProfileAllowedLabelRule(new ArrayList<>()),
                        new ScheduledAllocationProfileRequiredCounterpartyRule("scheduled allocation profile needs this field"),
                        new ScheduledAllocationProfileFiscalPeriodLengthRule(255),
                        new ScheduledAllocationProfileRequiredFiscalPeriodRule("scheduled allocation profile needs a value"),
                        new ScheduledAllocationProfileLabelLengthRule(86400))));
    }
}
