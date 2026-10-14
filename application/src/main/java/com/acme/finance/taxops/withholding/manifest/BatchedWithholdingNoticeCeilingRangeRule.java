package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedWithholdingNoticeCeilingRangeRule(double min, double max) implements BatchedWithholdingNoticeRule {
    @Override
    public List<String> check(BatchedWithholdingNotice item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
