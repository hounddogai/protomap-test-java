package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationAuditAdjuster(double step) implements EliminationAuditFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
