package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public record TieredFundTierRequiredCodeRule(String message) implements TieredFundTierRule {
    @Override
    public List<String> check(TieredFundTier item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
