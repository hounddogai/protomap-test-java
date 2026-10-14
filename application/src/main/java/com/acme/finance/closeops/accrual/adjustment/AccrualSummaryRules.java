package com.acme.finance.closeops.accrual.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class AccrualSummaryRules {
    private AccrualSummaryRules() {}

    public static AccrualSummaryValidator defaultAccrualSummaryValidator() {
        return new AccrualSummaryValidator(
                new ArrayList<>(List.of(
                        new AccrualSummaryCodeLengthRule(32),
                        new AccrualSummaryNameLengthRule(120),
                        new AccrualSummaryRequiredOwnerIdRule("accrual summary needs a value"),
                        new AccrualSummaryPhoneLengthRule(80),
                        new AccrualSummaryTenorDaysRangeRule(16, 255))));
    }
}
