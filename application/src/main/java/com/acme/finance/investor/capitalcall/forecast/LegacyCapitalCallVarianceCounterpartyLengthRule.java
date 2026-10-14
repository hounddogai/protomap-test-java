package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.List;

public record LegacyCapitalCallVarianceCounterpartyLengthRule(int maxLength) implements LegacyCapitalCallVarianceRule {
    @Override
    public List<String> check(LegacyCapitalCallVariance item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
