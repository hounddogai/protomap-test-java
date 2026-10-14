package com.acme.finance.credit.rating.group;

import java.util.ArrayList;
import java.util.List;

public record RatingSummaryCodeLengthRule(int maxLength) implements RatingSummaryRule {
    @Override
    public List<String> check(RatingSummary item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
