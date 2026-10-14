package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public record NexusForecastRevisionRangeRule(int min, int max) implements NexusForecastRule {
    @Override
    public List<String> check(NexusForecast item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
