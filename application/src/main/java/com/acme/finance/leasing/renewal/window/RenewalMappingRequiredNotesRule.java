package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;
import java.util.List;

public record RenewalMappingRequiredNotesRule(String message) implements RenewalMappingRule {
    @Override
    public List<String> check(RenewalMapping item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
