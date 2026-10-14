package com.acme.finance.investor.fund.agreement;

import java.util.Map;

public record SourcePendingFundSlotAdjuster(Map<String, Double> factors) implements PendingFundSlotFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(PendingFundSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
