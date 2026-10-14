package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitGroupRequiredCodeRule(String message) implements GlobalSpendLimitGroupRule {
    @Override
    public List<String> check(GlobalSpendLimitGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
