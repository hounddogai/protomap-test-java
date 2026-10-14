package com.acme.finance.revrec.billing.billingsegment;

import java.util.Map;

public record TitleStrictBillingSlotAdjuster(Map<String, Double> factors) implements StrictBillingSlotModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(StrictBillingSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
