package com.acme.finance.investor.allocation.rule;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationRuleRequiredPhoneRule(String message) implements RegionalAllocationRuleRule {
    @Override
    public List<String> check(RegionalAllocationRule item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
