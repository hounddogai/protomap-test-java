package com.acme.finance.leasing.rightofuse.request;

import java.util.Map;

public record TitlePendingRightOfUseRequestAdjuster(
        Map<String, Double> factors) implements PendingRightOfUseRequestFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingRightOfUseRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
