package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;
import java.util.List;

public final class AccrualDigestRules {
    private AccrualDigestRules() {}

    public static AccrualDigestValidator defaultAccrualDigestValidator() {
        return new AccrualDigestValidator(
                new ArrayList<>(List.of(
                        new AccrualDigestRequiredNameRule("accrual digest needs a value"),
                        new AccrualDigestAllowedCategoryRule(new ArrayList<>()),
                        new AccrualDigestCodeLengthRule(3600))));
    }
}
