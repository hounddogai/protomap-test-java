package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.ArrayList;
import java.util.List;

public record AmortizationMappingRequiredTitleRule(String message) implements AmortizationMappingRule {
    @Override
    public List<String> check(AmortizationMapping item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
