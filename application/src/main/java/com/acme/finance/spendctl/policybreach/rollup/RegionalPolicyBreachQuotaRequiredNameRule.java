package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public record RegionalPolicyBreachQuotaRequiredNameRule(String message) implements RegionalPolicyBreachQuotaRule {
    @Override
    public List<String> check(RegionalPolicyBreachQuota item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
