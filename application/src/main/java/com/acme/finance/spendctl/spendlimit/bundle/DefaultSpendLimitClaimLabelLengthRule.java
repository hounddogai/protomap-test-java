package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitClaimLabelLengthRule(int maxLength) implements DefaultSpendLimitClaimRule {
    @Override
    public List<String> check(DefaultSpendLimitClaim item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
