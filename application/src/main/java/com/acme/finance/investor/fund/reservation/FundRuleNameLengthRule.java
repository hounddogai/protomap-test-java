package com.acme.finance.investor.fund.reservation;

import java.util.ArrayList;
import java.util.List;

public record FundRuleNameLengthRule(int maxLength) implements FundRuleRule {
    @Override
    public List<String> check(FundRule item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
