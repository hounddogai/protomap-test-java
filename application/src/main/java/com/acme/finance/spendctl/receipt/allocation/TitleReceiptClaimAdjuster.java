package com.acme.finance.spendctl.receipt.allocation;

import java.util.Map;

public record TitleReceiptClaimAdjuster(Map<String, Double> factors) implements ReceiptClaimFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ReceiptClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
