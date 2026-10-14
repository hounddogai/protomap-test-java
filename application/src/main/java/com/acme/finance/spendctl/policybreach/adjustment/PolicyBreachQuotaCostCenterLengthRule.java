package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachQuotaCostCenterLengthRule(int maxLength) implements PolicyBreachQuotaRule {
    @Override
    public List<String> check(PolicyBreachQuota item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
