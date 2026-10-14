package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FundTierCodePrefixRule(String prefix) implements FundTierRule {
    @Override
    public List<String> check(FundTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
