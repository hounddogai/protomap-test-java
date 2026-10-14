package com.acme.finance.investor.fund.batch;

import java.util.Map;

public record LabelPendingFundAssignmentAdjuster(Map<String, Double> factors) implements PendingFundAssignmentAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PendingFundAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
