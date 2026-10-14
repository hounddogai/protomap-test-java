package com.acme.finance.investor.fund.assignment;

import java.util.Map;

public record LabelFundAssignmentAdjuster(Map<String, Double> factors) implements FundAssignmentAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(FundAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
