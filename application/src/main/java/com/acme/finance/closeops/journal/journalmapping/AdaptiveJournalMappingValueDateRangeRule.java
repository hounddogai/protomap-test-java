package com.acme.finance.closeops.journal.journalmapping;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveJournalMappingValueDateRangeRule(int min, int max) implements AdaptiveJournalMappingRule {
    @Override
    public List<String> check(AdaptiveJournalMapping item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
