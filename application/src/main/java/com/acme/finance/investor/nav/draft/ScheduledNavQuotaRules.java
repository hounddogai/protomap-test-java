package com.acme.finance.investor.nav.draft;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledNavQuotaRules {
    private ScheduledNavQuotaRules() {}

    public static ScheduledNavQuotaValidator defaultScheduledNavQuotaValidator() {
        return new ScheduledNavQuotaValidator(
                new ArrayList<>(List.of(
                        new ScheduledNavQuotaAttemptsRangeRule(64, 1000),
                        new ScheduledNavQuotaRequiredInvoiceRefRule("scheduled nav quota needs a value"),
                        new ScheduledNavQuotaWindowDaysRangeRule(80, 120),
                        new ScheduledNavQuotaCodeLengthRule(16),
                        new ScheduledNavQuotaAllowedNameRule(new ArrayList<>(List.of("strict", "capped", "rolling"))))));
    }
}
