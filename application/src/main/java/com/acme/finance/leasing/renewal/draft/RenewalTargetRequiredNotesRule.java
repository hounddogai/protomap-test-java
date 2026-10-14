package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.List;

public record RenewalTargetRequiredNotesRule(String message) implements RenewalTargetRule {
    @Override
    public List<String> check(RenewalTarget item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
