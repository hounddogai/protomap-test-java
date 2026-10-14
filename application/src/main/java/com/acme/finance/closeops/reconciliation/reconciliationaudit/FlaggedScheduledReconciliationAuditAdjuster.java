package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledReconciliationAuditAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledReconciliationAuditStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledReconciliationAudit item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
