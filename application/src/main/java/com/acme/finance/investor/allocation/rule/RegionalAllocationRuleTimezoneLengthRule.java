package com.acme.finance.investor.allocation.rule;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationRuleTimezoneLengthRule(int maxLength) implements RegionalAllocationRuleRule {
    @Override
    public List<String> check(RegionalAllocationRule item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
