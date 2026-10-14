package com.acme.finance.leasing.lease.rule;

import java.util.ArrayList;
import java.util.List;

public record DefaultLeaseRuleRequiredCodeRule(String message) implements DefaultLeaseRuleRule {
    @Override
    public List<String> check(DefaultLeaseRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
