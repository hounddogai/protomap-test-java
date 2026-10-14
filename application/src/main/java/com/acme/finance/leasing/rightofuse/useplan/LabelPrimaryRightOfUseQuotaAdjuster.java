package com.acme.finance.leasing.rightofuse.useplan;

import java.util.Map;

public record LabelPrimaryRightOfUseQuotaAdjuster(
        Map<String, Double> factors) implements PrimaryRightOfUseQuotaAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PrimaryRightOfUseQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
