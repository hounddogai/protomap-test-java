package com.acme.finance.investor.fund.preference;

import java.util.ArrayList;
import java.util.List;

public record FundRequestTitleLengthRule(int maxLength) implements FundRequestRule {
    @Override
    public List<String> check(FundRequest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
