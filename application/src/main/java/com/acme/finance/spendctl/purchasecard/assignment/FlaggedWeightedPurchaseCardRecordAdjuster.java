package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedPurchaseCardRecordAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedPurchaseCardRecordModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedPurchaseCardRecord item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
