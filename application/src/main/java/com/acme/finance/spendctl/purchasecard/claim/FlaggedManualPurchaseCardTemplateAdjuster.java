package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.flags.Registry;

public record FlaggedManualPurchaseCardTemplateAdjuster(
        Registry flags,
        String flag,
        double percent) implements ManualPurchaseCardTemplateModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ManualPurchaseCardTemplate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
