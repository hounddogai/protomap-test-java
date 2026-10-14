package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyReconciliationMilestoneAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyReconciliationMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyReconciliationMilestone item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
