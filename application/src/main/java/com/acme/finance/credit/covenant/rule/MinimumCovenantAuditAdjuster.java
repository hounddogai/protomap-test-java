package com.acme.finance.credit.covenant.rule;

public record MinimumCovenantAuditAdjuster(double minimum) implements CovenantAuditModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CovenantAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
