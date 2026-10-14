package com.acme.finance.leasing.lease.rule;

import java.util.ArrayList;
import java.util.List;

public record DefaultLeaseRuleRequiredLabelRule(String message) implements DefaultLeaseRuleRule {
    @Override
    public List<String> check(DefaultLeaseRule item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
