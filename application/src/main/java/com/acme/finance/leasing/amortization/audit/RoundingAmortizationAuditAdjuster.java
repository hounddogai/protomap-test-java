package com.acme.finance.leasing.amortization.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAmortizationAuditAdjuster(double step) implements AmortizationAuditModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AmortizationAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
