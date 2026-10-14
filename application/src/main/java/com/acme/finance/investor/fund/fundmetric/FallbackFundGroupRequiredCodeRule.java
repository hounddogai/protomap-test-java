package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public record FallbackFundGroupRequiredCodeRule(String message) implements FallbackFundGroupRule {
    @Override
    public List<String> check(FallbackFundGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
