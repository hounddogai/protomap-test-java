package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.List;

public record ScheduledNexusLedgerGraceDaysRangeRule(int min, int max) implements ScheduledNexusLedgerRule {
    @Override
    public List<String> check(ScheduledNexusLedger item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
