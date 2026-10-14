package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStatutoryReturnAuditAdjuster(
        Registry flags,
        String flag,
        double percent) implements StatutoryReturnAuditFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StatutoryReturnAudit item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
