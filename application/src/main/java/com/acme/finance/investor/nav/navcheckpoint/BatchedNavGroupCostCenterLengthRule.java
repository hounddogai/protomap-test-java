package com.acme.finance.investor.nav.navcheckpoint;

import java.util.ArrayList;
import java.util.List;

public record BatchedNavGroupCostCenterLengthRule(int maxLength) implements BatchedNavGroupRule {
    @Override
    public List<String> check(BatchedNavGroup item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
