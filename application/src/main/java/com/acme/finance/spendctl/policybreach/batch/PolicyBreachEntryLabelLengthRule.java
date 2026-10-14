package com.acme.finance.spendctl.policybreach.batch;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachEntryLabelLengthRule(int maxLength) implements PolicyBreachEntryRule {
    @Override
    public List<String> check(PolicyBreachEntry item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
