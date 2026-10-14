package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public record TieredFundTierFiscalPeriodLengthRule(int maxLength) implements TieredFundTierRule {
    @Override
    public List<String> check(TieredFundTier item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
