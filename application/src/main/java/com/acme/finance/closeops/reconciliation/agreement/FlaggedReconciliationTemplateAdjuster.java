package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedReconciliationTemplateAdjuster(
        Registry flags,
        String flag,
        double percent) implements ReconciliationTemplateModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ReconciliationTemplate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
