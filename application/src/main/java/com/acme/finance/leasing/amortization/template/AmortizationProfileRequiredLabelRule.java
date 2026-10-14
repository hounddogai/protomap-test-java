package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record AmortizationProfileRequiredLabelRule(String message) implements AmortizationProfileRule {
    @Override
    public List<String> check(AmortizationProfile item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
