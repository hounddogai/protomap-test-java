package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxLotCheckpointVersionRangeRule(int min, int max) implements PendingTaxLotCheckpointRule {
    @Override
    public List<String> check(PendingTaxLotCheckpoint item) {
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
