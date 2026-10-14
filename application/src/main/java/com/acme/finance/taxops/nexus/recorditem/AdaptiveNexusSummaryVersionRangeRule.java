package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveNexusSummaryVersionRangeRule(int min, int max) implements AdaptiveNexusSummaryRule {
    @Override
    public List<String> check(AdaptiveNexusSummary item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
