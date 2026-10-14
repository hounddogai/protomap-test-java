package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingRuleNotesLengthRule(int maxLength) implements ScheduledFilingRuleRule {
    @Override
    public List<String> check(ScheduledFilingRule item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
