package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;

public record RegionalBillingEstimateCodeLengthRule(int maxLength) implements RegionalBillingEstimateRule {
    @Override
    public List<String> check(RegionalBillingEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
