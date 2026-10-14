package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalFundRecordCodePrefixRule(String prefix) implements SeasonalFundRecordRule {
    @Override
    public List<String> check(SeasonalFundRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
