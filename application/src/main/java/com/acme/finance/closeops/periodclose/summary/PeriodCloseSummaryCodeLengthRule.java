package com.acme.finance.closeops.periodclose.summary;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseSummaryCodeLengthRule(int maxLength) implements PeriodCloseSummaryRule {
    @Override
    public List<String> check(PeriodCloseSummary item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
