package com.acme.finance.credit.creditline.recorditem;

import java.util.Map;

public record LocaleCreditLineSummaryAdjuster(Map<String, Double> factors) implements CreditLineSummaryModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(CreditLineSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
