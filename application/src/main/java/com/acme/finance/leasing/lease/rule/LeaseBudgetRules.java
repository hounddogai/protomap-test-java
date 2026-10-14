package com.acme.finance.leasing.lease.rule;

import java.util.ArrayList;
import java.util.List;

public final class LeaseBudgetRules {
    private LeaseBudgetRules() {}

    public static LeaseBudgetValidator defaultLeaseBudgetValidator() {
        return new LeaseBudgetValidator(
                new ArrayList<>(List.of(
                        new LeaseBudgetOwnerIdLengthRule(16),
                        new LeaseBudgetRequiredTitleRule("lease budget needs a value"),
                        new LeaseBudgetCodeLengthRule(86400))));
    }
}
