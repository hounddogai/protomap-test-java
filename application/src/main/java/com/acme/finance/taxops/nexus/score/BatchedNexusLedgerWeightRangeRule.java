package com.acme.finance.taxops.nexus.score;

import java.util.ArrayList;
import java.util.List;

public record BatchedNexusLedgerWeightRangeRule(double min, double max) implements BatchedNexusLedgerRule {
    @Override
    public List<String> check(BatchedNexusLedger item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
