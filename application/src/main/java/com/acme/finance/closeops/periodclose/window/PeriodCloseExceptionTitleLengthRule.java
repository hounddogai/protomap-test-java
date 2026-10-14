package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseExceptionTitleLengthRule(int maxLength) implements PeriodCloseExceptionRule {
    @Override
    public List<String> check(PeriodCloseException item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
