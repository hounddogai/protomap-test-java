package com.acme.finance.leasing.amortization.variance;

import java.util.ArrayList;
import java.util.List;

public record AmortizationVarianceNameLengthRule(int maxLength) implements AmortizationVarianceRule {
    @Override
    public List<String> check(AmortizationVariance item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
