package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public record FallbackFundGroupTitleLengthRule(int maxLength) implements FallbackFundGroupRule {
    @Override
    public List<String> check(FallbackFundGroup item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
