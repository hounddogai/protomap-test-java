package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public record RegionalPolicyBreachQuotaCodeLengthRule(int maxLength) implements RegionalPolicyBreachQuotaRule {
    @Override
    public List<String> check(RegionalPolicyBreachQuota item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
