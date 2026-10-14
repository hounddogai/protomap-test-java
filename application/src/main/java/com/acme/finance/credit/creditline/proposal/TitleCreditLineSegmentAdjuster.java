package com.acme.finance.credit.creditline.proposal;

import java.util.Map;

public record TitleCreditLineSegmentAdjuster(Map<String, Double> factors) implements CreditLineSegmentModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(CreditLineSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
