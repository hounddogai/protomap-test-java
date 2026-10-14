package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.List;

public record ValidationEntryRequiredLabelRule(String message) implements ValidationEntryRule {
    @Override
    public List<String> check(ValidationEntry item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
