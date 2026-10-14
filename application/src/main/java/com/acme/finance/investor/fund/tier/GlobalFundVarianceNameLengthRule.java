package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public record GlobalFundVarianceNameLengthRule(int maxLength) implements GlobalFundVarianceRule {
    @Override
    public List<String> check(GlobalFundVariance item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
