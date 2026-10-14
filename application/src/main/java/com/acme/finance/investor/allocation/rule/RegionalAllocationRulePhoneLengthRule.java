package com.acme.finance.investor.allocation.rule;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationRulePhoneLengthRule(int maxLength) implements RegionalAllocationRuleRule {
    @Override
    public List<String> check(RegionalAllocationRule item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
