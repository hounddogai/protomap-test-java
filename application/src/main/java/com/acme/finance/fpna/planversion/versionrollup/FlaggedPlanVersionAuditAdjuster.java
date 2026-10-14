package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPlanVersionAuditAdjuster(
        Registry flags,
        String flag,
        double percent) implements PlanVersionAuditFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PlanVersionAudit item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
