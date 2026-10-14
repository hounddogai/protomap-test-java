package com.acme.finance.spendctl.purchasecard.policy;

import java.util.Map;

public record LabelManualPurchaseCardSlotAdjuster(Map<String, Double> factors) implements ManualPurchaseCardSlotFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ManualPurchaseCardSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
