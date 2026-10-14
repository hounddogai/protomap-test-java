package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;

public record FundWindowLabelLengthRule(int maxLength) implements FundWindowRule {
    @Override
    public List<String> check(FundWindow item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
