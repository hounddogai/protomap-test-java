package com.acme.finance.leasing.amortization.audit;

public record MinimumAmortizationAuditAdjuster(double minimum) implements AmortizationAuditModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AmortizationAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
