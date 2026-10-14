package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public record TieredFundTierActiveGuardRule(double limit) implements TieredFundTierRule {
    @Override
    public List<String> check(TieredFundTier item) {
        if (item.isActive() && item.getMinimum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("minimum %s exceeds %s while active", item.getMinimum(), limit)));
        }
        return new ArrayList<>();
    }
}
