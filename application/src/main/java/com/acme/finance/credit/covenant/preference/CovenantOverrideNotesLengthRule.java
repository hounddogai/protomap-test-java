package com.acme.finance.credit.covenant.preference;

import java.util.ArrayList;
import java.util.List;

public record CovenantOverrideNotesLengthRule(int maxLength) implements CovenantOverrideRule {
    @Override
    public List<String> check(CovenantOverride item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
