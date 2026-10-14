package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record LenientFilingWindowNotesLengthRule(int maxLength) implements LenientFilingWindowRule {
    @Override
    public List<String> check(LenientFilingWindow item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
