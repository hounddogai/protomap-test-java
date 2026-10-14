package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantAuditAdjuster(double step) implements CovenantAuditModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
