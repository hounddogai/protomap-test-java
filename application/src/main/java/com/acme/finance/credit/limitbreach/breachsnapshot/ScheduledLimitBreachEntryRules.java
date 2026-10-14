package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledLimitBreachEntryRules {
    private ScheduledLimitBreachEntryRules() {}

    public static ScheduledLimitBreachEntryValidator defaultScheduledLimitBreachEntryValidator() {
        return new ScheduledLimitBreachEntryValidator(
                new ArrayList<>(List.of(
                        new ScheduledLimitBreachEntryRequiredFiscalPeriodRule("scheduled limit breach entry needs this field"),
                        new ScheduledLimitBreachEntryCodePrefixRule("REF"),
                        new ScheduledLimitBreachEntryInvoiceRefLengthRule(86400),
                        new ScheduledLimitBreachEntryFiscalPeriodLengthRule(16))));
    }
}
