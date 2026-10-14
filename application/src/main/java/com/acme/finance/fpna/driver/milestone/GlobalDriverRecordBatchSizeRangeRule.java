package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;

public record GlobalDriverRecordBatchSizeRangeRule(int min, int max) implements GlobalDriverRecordRule {
    @Override
    public List<String> check(GlobalDriverRecord item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
