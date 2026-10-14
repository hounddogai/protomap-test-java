package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseDraftLabelLengthRule(int maxLength) implements PeriodCloseDraftRule {
    @Override
    public List<String> check(PeriodCloseDraft item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
