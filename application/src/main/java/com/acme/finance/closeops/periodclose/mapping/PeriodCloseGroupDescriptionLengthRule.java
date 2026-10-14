package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseGroupDescriptionLengthRule(int maxLength) implements PeriodCloseGroupRule {
    @Override
    public List<String> check(PeriodCloseGroup item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
