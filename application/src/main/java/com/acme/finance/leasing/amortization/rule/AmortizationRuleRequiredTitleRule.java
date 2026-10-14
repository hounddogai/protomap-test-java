package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public record AmortizationRuleRequiredTitleRule(String message) implements AmortizationRuleRule {
    @Override
    public List<String> check(AmortizationRule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
