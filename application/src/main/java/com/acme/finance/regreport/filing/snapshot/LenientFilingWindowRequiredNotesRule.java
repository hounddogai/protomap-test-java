package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record LenientFilingWindowRequiredNotesRule(String message) implements LenientFilingWindowRule {
    @Override
    public List<String> check(LenientFilingWindow item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
