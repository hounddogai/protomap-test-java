package com.acme.finance.closeops.elimination.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientEliminationAuditAdjuster(double step) implements LenientEliminationAuditModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientEliminationAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
