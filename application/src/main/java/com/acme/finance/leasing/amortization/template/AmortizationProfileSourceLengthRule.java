package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record AmortizationProfileSourceLengthRule(int maxLength) implements AmortizationProfileRule {
    @Override
    public List<String> check(AmortizationProfile item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
