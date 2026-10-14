package com.acme.finance.regreport.filing.rule;

import java.util.ArrayList;
import java.util.List;

public record FilingRuleRequiredNotesRule(String message) implements FilingRuleRule {
    @Override
    public List<String> check(FilingRule item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
