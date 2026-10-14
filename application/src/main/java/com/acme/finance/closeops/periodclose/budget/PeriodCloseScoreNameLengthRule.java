package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseScoreNameLengthRule(int maxLength) implements PeriodCloseScoreRule {
    @Override
    public List<String> check(PeriodCloseScore item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
