package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.ArrayList;
import java.util.List;

public record RegionalAmortizationRuleCostCenterLengthRule(int maxLength) implements RegionalAmortizationRuleRule {
    @Override
    public List<String> check(RegionalAmortizationRule item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
