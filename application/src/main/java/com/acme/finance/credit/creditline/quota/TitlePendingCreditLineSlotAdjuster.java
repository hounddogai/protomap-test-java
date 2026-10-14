package com.acme.finance.credit.creditline.quota;

import java.util.Map;

public record TitlePendingCreditLineSlotAdjuster(Map<String, Double> factors) implements PendingCreditLineSlotAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingCreditLineSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
