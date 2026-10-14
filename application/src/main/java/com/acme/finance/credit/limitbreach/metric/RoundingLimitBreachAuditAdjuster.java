package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLimitBreachAuditAdjuster(double step) implements LimitBreachAuditModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LimitBreachAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
