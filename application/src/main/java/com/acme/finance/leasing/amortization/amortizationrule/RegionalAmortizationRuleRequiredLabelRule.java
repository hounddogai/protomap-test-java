package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.ArrayList;
import java.util.List;

public record RegionalAmortizationRuleRequiredLabelRule(String message) implements RegionalAmortizationRuleRule {
    @Override
    public List<String> check(RegionalAmortizationRule item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
