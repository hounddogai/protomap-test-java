package com.acme.finance.leasing.amortization.baseline;

import java.util.ArrayList;
import java.util.List;

public record AmortizationAdjustmentCategoryLengthRule(int maxLength) implements AmortizationAdjustmentRule {
    @Override
    public List<String> check(AmortizationAdjustment item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
