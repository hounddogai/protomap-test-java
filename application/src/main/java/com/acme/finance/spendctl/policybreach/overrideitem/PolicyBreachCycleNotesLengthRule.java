package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachCycleNotesLengthRule(int maxLength) implements PolicyBreachCycleRule {
    @Override
    public List<String> check(PolicyBreachCycle item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
