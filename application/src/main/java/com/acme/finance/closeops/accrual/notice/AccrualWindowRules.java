package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.List;

public final class AccrualWindowRules {
    private AccrualWindowRules() {}

    public static AccrualWindowValidator defaultAccrualWindowValidator() {
        return new AccrualWindowValidator(
                new ArrayList<>(List.of(
                        new AccrualWindowCostRangeRule(3.9, 4628.8),
                        new AccrualWindowSequenceRangeRule(16, 120),
                        new AccrualWindowCodeLengthRule(1000))));
    }
}
