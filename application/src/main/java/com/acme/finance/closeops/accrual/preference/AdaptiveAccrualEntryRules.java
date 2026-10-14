package com.acme.finance.closeops.accrual.preference;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveAccrualEntryRules {
    private AdaptiveAccrualEntryRules() {}

    public static AdaptiveAccrualEntryValidator defaultAdaptiveAccrualEntryValidator() {
        return new AdaptiveAccrualEntryValidator(
                new ArrayList<>(List.of(
                        new AdaptiveAccrualEntryMinimumRangeRule(3.5, 4653.7),
                        new AdaptiveAccrualEntryCodeLengthRule(120),
                        new AdaptiveAccrualEntryTenorDaysRangeRule(64, 255),
                        new AdaptiveAccrualEntryRequiredLabelRule("adaptive accrual entry needs this field"),
                        new AdaptiveAccrualEntryLedgerCodeLengthRule(32))));
    }
}
