package com.acme.finance.spendctl.purchasecard.cardtier;

import java.util.Map;

public record ChannelPurchaseCardDigestAdjuster(Map<String, Double> factors) implements PurchaseCardDigestModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(PurchaseCardDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
