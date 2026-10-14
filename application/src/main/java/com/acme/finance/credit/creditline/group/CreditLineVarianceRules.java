package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineVarianceRules {
    private CreditLineVarianceRules() {}

    public static CreditLineVarianceValidator defaultCreditLineVarianceValidator() {
        return new CreditLineVarianceValidator(
                new ArrayList<>(List.of(
                        new CreditLineVarianceRequiredCodeRule("credit line variance needs this field"),
                        new CreditLineVarianceTenorDaysRangeRule(80, 80),
                        new CreditLineVarianceUnitLengthRule(64),
                        new CreditLineVarianceGraceDaysRangeRule(64, 3600),
                        new CreditLineVarianceRequiredNameRule("credit line variance needs a value"))));
    }
}
