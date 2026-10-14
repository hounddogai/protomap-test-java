package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseSummaryCountryLengthRule(int maxLength) implements RightOfUseSummaryRule {
    @Override
    public List<String> check(RightOfUseSummary item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
