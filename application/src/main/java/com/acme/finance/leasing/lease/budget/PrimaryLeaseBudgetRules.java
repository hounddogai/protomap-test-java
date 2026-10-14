package com.acme.finance.leasing.lease.budget;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryLeaseBudgetRules {
    private PrimaryLeaseBudgetRules() {}

    public static PrimaryLeaseBudgetValidator defaultPrimaryLeaseBudgetValidator() {
        return new PrimaryLeaseBudgetValidator(
                new ArrayList<>(List.of(
                        new PrimaryLeaseBudgetAllowedCounterpartyRule(new ArrayList<>(List.of("default", "scheduled"))),
                        new PrimaryLeaseBudgetWindowDaysRangeRule(32, 255),
                        new PrimaryLeaseBudgetCodeLengthRule(16))));
    }
}
