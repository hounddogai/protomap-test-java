package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public record AmortizationRuleTitleLengthRule(int maxLength) implements AmortizationRuleRule {
    @Override
    public List<String> check(AmortizationRule item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
