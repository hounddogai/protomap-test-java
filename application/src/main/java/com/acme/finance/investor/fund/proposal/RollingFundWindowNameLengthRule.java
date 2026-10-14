package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;
import java.util.List;

public record RollingFundWindowNameLengthRule(int maxLength) implements RollingFundWindowRule {
    @Override
    public List<String> check(RollingFundWindow item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
