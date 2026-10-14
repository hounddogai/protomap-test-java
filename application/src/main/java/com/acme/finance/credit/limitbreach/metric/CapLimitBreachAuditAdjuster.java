package com.acme.finance.credit.limitbreach.metric;

public record CapLimitBreachAuditAdjuster(double cap) implements LimitBreachAuditModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LimitBreachAudit item, double value) {
        return Math.min(value, cap);
    }
}
