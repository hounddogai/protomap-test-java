package com.acme.finance.fpna.variance.notice;

import java.util.Map;

public record SourcePrimaryVarianceNoticeAdjuster(Map<String, Double> factors) implements PrimaryVarianceNoticeFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(PrimaryVarianceNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
