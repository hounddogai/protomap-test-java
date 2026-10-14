package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public record FallbackFundGroupRequiredCurrencyRule(String message) implements FallbackFundGroupRule {
    @Override
    public List<String> check(FallbackFundGroup item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
