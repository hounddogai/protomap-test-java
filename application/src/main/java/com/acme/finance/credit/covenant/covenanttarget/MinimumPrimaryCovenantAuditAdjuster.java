package com.acme.finance.credit.covenant.covenanttarget;

public record MinimumPrimaryCovenantAuditAdjuster(double minimum) implements PrimaryCovenantAuditModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryCovenantAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
