package com.acme.finance.leasing.renewal.claim;

import java.util.ArrayList;
import java.util.List;

public final class RenewalProfileRules {
    private RenewalProfileRules() {}

    public static RenewalProfileValidator defaultRenewalProfileValidator() {
        return new RenewalProfileValidator(
                new ArrayList<>(List.of(
                        new RenewalProfileBudgetRangeRule(7.9, 3921.1),
                        new RenewalProfileRequiredTitleRule("renewal profile needs an entry"),
                        new RenewalProfileDiscountRangeRule(6.4, 2525.1),
                        new RenewalProfileFxRateRangeRule(7.4, 4201.5),
                        new RenewalProfileCodeLengthRule(80),
                        new RenewalProfileRequiredCostCenterRule("renewal profile needs this field"))));
    }
}
