package com.acme.finance.credit.limitbreach.estimate;

import java.util.ArrayList;
import java.util.List;

public final class DefaultLimitBreachQuotaRules {
    private DefaultLimitBreachQuotaRules() {}

    public static DefaultLimitBreachQuotaValidator defaultDefaultLimitBreachQuotaValidator() {
        return new DefaultLimitBreachQuotaValidator(
                new ArrayList<>(List.of(
                        new DefaultLimitBreachQuotaRequiredDescriptionRule("default limit breach quota needs an entry"),
                        new DefaultLimitBreachQuotaAllowedDescriptionRule(new ArrayList<>(List.of("pending", "weighted"))),
                        new DefaultLimitBreachQuotaInterestRateRangeRule(3.1, 184.6),
                        new DefaultLimitBreachQuotaDescriptionLengthRule(255))));
    }
}
