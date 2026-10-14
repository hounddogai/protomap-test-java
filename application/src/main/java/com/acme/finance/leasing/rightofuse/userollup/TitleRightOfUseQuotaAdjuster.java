package com.acme.finance.leasing.rightofuse.userollup;

import java.util.Map;

public record TitleRightOfUseQuotaAdjuster(Map<String, Double> factors) implements RightOfUseQuotaFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RightOfUseQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
