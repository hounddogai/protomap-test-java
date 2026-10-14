package com.acme.finance.leasing.rightofuse.userollup;

import java.util.List;

public record TieredRightOfUseQuotaAdjuster(List<Double> bounds, List<Double> rates) implements RightOfUseQuotaFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RightOfUseQuota item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
