package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public record TaxLotBatchMaximumRangeRule(double min, double max) implements TaxLotBatchRule {
    @Override
    public List<String> check(TaxLotBatch item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
