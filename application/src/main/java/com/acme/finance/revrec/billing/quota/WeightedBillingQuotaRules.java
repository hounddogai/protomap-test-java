package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.List;

public final class WeightedBillingQuotaRules {
    private WeightedBillingQuotaRules() {}

    public static WeightedBillingQuotaValidator defaultWeightedBillingQuotaValidator() {
        return new WeightedBillingQuotaValidator(
                new ArrayList<>(List.of(
                        new WeightedBillingQuotaMaximumRangeRule(3.7, 306.9),
                        new WeightedBillingQuotaCodePrefixRule("X"),
                        new WeightedBillingQuotaCountryLengthRule(64))));
    }
}
