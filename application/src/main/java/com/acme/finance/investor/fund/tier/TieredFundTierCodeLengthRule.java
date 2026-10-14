package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public record TieredFundTierCodeLengthRule(int maxLength) implements TieredFundTierRule {
    @Override
    public List<String> check(TieredFundTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
