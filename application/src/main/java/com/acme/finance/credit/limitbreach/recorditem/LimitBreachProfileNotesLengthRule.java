package com.acme.finance.credit.limitbreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachProfileNotesLengthRule(int maxLength) implements LimitBreachProfileRule {
    @Override
    public List<String> check(LimitBreachProfile item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
