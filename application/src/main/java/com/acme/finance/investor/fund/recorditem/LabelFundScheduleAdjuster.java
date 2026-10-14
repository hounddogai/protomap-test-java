package com.acme.finance.investor.fund.recorditem;

import java.util.Map;

public record LabelFundScheduleAdjuster(Map<String, Double> factors) implements FundScheduleFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(FundSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
