package com.acme.finance.investor.fund.metric;

import java.util.ArrayList;
import java.util.List;

public record FundVarianceRequiredCurrencyRule(String message) implements FundVarianceRule {
    @Override
    public List<String> check(FundVariance item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
