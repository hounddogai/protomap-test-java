package com.acme.finance.closeops.accrual.tier;

import java.util.ArrayList;
import java.util.List;

public record AccrualTierCodeLengthRule(int maxLength) implements AccrualTierRule {
    @Override
    public List<String> check(AccrualTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
