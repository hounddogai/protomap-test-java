package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitClaimCodeLengthRule(int maxLength) implements DefaultSpendLimitClaimRule {
    @Override
    public List<String> check(DefaultSpendLimitClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
