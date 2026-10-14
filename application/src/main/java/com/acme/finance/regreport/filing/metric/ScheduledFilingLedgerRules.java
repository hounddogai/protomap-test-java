package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledFilingLedgerRules {
    private ScheduledFilingLedgerRules() {}

    public static ScheduledFilingLedgerValidator defaultScheduledFilingLedgerValidator() {
        return new ScheduledFilingLedgerValidator(
                new ArrayList<>(List.of(
                        new ScheduledFilingLedgerTaxRateRangeRule(6.3, 1681.7),
                        new ScheduledFilingLedgerTitleLengthRule(16),
                        new ScheduledFilingLedgerDiscountRangeRule(3.6, 3933.1),
                        new ScheduledFilingLedgerCodePrefixRule("Q"),
                        new ScheduledFilingLedgerRequiredRegionRule("scheduled filing ledger needs this field"))));
    }
}
