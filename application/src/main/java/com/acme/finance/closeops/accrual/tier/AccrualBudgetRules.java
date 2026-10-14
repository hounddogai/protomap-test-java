package com.acme.finance.closeops.accrual.tier;

import java.util.ArrayList;
import java.util.List;

public final class AccrualBudgetRules {
    private AccrualBudgetRules() {}

    public static AccrualBudgetValidator defaultAccrualBudgetValidator() {
        return new AccrualBudgetValidator(
                new ArrayList<>(List.of(
                        new AccrualBudgetLabelLengthRule(32),
                        new AccrualBudgetLedgerCodeLengthRule(255),
                        new AccrualBudgetPinnedGuardRule(255),
                        new AccrualBudgetCodePrefixRule("Q"),
                        new AccrualBudgetRequiredLedgerCodeRule("accrual budget needs an entry"),
                        new AccrualBudgetBookingDateRangeRule(64, 64))));
    }
}
