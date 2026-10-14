package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineEstimateRules {
    private CreditLineEstimateRules() {}

    public static CreditLineEstimateValidator defaultCreditLineEstimateValidator() {
        return new CreditLineEstimateValidator(
                new ArrayList<>(List.of(
                        new CreditLineEstimateVersionRangeRule(16, 1000),
                        new CreditLineEstimateActiveGuardRule(255),
                        new CreditLineEstimateNameLengthRule(86400))));
    }
}
