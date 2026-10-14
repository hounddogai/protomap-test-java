package com.acme.finance.investor.fund.target;

import java.util.ArrayList;
import java.util.List;

public record FundGroupTitleLengthRule(int maxLength) implements FundGroupRule {
    @Override
    public List<String> check(FundGroup item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
