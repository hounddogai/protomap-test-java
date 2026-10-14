package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyReconciliationAuditAdjuster(double step) implements LegacyReconciliationAuditFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyReconciliationAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
