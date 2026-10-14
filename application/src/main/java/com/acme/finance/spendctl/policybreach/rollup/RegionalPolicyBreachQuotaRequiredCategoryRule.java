package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public record RegionalPolicyBreachQuotaRequiredCategoryRule(String message) implements RegionalPolicyBreachQuotaRule {
    @Override
    public List<String> check(RegionalPolicyBreachQuota item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
