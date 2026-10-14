package com.acme.finance.spendctl.purchasecard.budget;

import java.util.Map;

public record ChannelPurchaseCardRequestAdjuster(Map<String, Double> factors) implements PurchaseCardRequestAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(PurchaseCardRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
