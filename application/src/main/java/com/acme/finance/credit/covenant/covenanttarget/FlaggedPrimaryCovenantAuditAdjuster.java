package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryCovenantAuditAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryCovenantAuditModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryCovenantAudit item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
