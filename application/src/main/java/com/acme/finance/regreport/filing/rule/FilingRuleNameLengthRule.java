package com.acme.finance.regreport.filing.rule;

import java.util.ArrayList;
import java.util.List;

public record FilingRuleNameLengthRule(int maxLength) implements FilingRuleRule {
    @Override
    public List<String> check(FilingRule item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
