package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUseAuditAdjuster(double step) implements RightOfUseAuditModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUseAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
