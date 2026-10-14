package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCapitalCallRequestSourceLengthRule(int maxLength) implements SeasonalCapitalCallRequestRule {
    @Override
    public List<String> check(SeasonalCapitalCallRequest item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
