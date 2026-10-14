package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineMappingRules {
    private CreditLineMappingRules() {}

    public static CreditLineMappingValidator defaultCreditLineMappingValidator() {
        return new CreditLineMappingValidator(
                new ArrayList<>(List.of(
                        new CreditLineMappingRequiredTitleRule("credit line mapping needs an entry"),
                        new CreditLineMappingInterestRateRangeRule(6.5, 2461.7),
                        new CreditLineMappingEndsAtRangeRule(64, 255),
                        new CreditLineMappingEntityCodeLengthRule(255),
                        new CreditLineMappingTenorDaysRangeRule(80, 1000))));
    }
}
