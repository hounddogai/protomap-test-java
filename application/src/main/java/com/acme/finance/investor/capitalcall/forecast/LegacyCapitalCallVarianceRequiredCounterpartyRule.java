package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.List;

public record LegacyCapitalCallVarianceRequiredCounterpartyRule(
        String message) implements LegacyCapitalCallVarianceRule {
    @Override
    public List<String> check(LegacyCapitalCallVariance item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
