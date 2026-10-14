package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.List;

public record WeightedBillingQuotaCountryLengthRule(int maxLength) implements WeightedBillingQuotaRule {
    @Override
    public List<String> check(WeightedBillingQuota item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
