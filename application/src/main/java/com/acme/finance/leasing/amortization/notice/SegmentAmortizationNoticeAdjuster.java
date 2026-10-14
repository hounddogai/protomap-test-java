package com.acme.finance.leasing.amortization.notice;

import java.util.Map;

public record SegmentAmortizationNoticeAdjuster(Map<String, Double> factors) implements AmortizationNoticeAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(AmortizationNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
