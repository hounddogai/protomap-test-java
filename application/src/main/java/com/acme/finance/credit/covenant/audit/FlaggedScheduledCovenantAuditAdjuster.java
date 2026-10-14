package com.acme.finance.credit.covenant.audit;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledCovenantAuditAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledCovenantAuditModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledCovenantAudit item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
