package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;
import java.util.List;

public record RollingFundTierLocaleLengthRule(int maxLength) implements RollingFundTierRule {
    @Override
    public List<String> check(RollingFundTier item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
