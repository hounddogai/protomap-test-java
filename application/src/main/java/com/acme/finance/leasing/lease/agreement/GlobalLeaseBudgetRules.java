package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.List;

public final class GlobalLeaseBudgetRules {
    private GlobalLeaseBudgetRules() {}

    public static GlobalLeaseBudgetValidator defaultGlobalLeaseBudgetValidator() {
        return new GlobalLeaseBudgetValidator(
                new ArrayList<>(List.of(
                        new GlobalLeaseBudgetLabelLengthRule(3600),
                        new GlobalLeaseBudgetWindowDaysRangeRule(16, 80),
                        new GlobalLeaseBudgetAllowedCodeRule(new ArrayList<>(List.of("pending", "primary", "tiered"))))));
    }
}
