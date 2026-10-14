package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public record FallbackFundGroupCodeLengthRule(int maxLength) implements FallbackFundGroupRule {
    @Override
    public List<String> check(FallbackFundGroup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
