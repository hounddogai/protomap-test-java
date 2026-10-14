package com.acme.finance.taxops.taxlot.plan;

import java.util.Map;

public record ChannelTaxLotSnapshotAdjuster(Map<String, Double> factors) implements TaxLotSnapshotAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(TaxLotSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
