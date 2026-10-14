package com.acme.finance.closeops.periodclose.rule;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseTierTitleLengthRule(int maxLength) implements PeriodCloseTierRule {
    @Override
    public List<String> check(PeriodCloseTier item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
