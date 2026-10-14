package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.List;

public final class AccrualAgreementRules {
    private AccrualAgreementRules() {}

    public static AccrualAgreementValidator defaultAccrualAgreementValidator() {
        return new AccrualAgreementValidator(
                new ArrayList<>(List.of(
                        new AccrualAgreementRequiredNameRule("accrual agreement needs an entry"),
                        new AccrualAgreementCodePrefixRule("Q"),
                        new AccrualAgreementBudgetRangeRule(5.1, 2012.7),
                        new AccrualAgreementCostRangeRule(7.8, 2935.3))));
    }
}
