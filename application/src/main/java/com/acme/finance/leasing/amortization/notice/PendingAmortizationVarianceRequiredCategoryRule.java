package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.List;

public record PendingAmortizationVarianceRequiredCategoryRule(
        String message) implements PendingAmortizationVarianceRule {
    @Override
    public List<String> check(PendingAmortizationVariance item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
