package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitGroupRequiredLabelRule(String message) implements GlobalSpendLimitGroupRule {
    @Override
    public List<String> check(GlobalSpendLimitGroup item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
