package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.ArrayList;
import java.util.List;

public record CashPositionRecordCeilingRangeRule(double min, double max) implements CashPositionRecordRule {
    @Override
    public List<String> check(CashPositionRecord item) {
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
