package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCapitalCallRequestRequiredCodeRule(String message) implements SeasonalCapitalCallRequestRule {
    @Override
    public List<String> check(SeasonalCapitalCallRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
