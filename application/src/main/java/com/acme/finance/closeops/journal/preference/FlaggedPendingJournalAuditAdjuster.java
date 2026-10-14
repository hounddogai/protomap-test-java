package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPendingJournalAuditAdjuster(
        Registry flags,
        String flag,
        double percent) implements PendingJournalAuditFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PendingJournalAudit item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
