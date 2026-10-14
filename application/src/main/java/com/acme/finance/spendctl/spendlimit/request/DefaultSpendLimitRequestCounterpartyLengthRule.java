package com.acme.finance.spendctl.spendlimit.request;

import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitRequestCounterpartyLengthRule(int maxLength) implements DefaultSpendLimitRequestRule {
    @Override
    public List<String> check(DefaultSpendLimitRequest item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
