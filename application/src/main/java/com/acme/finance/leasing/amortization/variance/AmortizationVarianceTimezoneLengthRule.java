package com.acme.finance.leasing.amortization.variance;

import java.util.ArrayList;
import java.util.List;

public record AmortizationVarianceTimezoneLengthRule(int maxLength) implements AmortizationVarianceRule {
    @Override
    public List<String> check(AmortizationVariance item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
