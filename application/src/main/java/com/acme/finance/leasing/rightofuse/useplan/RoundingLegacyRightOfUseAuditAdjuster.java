package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyRightOfUseAuditAdjuster(double step) implements LegacyRightOfUseAuditFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyRightOfUseAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
