package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;

public record RegionalPoolLedgerSequenceRangeRule(int min, int max) implements RegionalPoolLedgerRule {
    @Override
    public List<String> check(RegionalPoolLedger item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
