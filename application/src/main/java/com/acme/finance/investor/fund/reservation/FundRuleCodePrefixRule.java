package com.acme.finance.investor.fund.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FundRuleCodePrefixRule(String prefix) implements FundRuleRule {
    @Override
    public List<String> check(FundRule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
