package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public record AmortizationRuleContactEmailLengthRule(int maxLength) implements AmortizationRuleRule {
    @Override
    public List<String> check(AmortizationRule item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
