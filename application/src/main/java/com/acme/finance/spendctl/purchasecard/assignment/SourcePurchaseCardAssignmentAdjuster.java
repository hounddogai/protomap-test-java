package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.Map;

public record SourcePurchaseCardAssignmentAdjuster(
        Map<String, Double> factors) implements PurchaseCardAssignmentFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(PurchaseCardAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
