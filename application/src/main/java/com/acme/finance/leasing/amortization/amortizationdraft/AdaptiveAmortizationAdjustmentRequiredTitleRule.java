package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAmortizationAdjustmentRequiredTitleRule(
        String message) implements AdaptiveAmortizationAdjustmentRule {
    @Override
    public List<String> check(AdaptiveAmortizationAdjustment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
