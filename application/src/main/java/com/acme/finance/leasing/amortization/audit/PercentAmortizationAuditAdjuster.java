package com.acme.finance.leasing.amortization.audit;

public record PercentAmortizationAuditAdjuster(double percent) implements AmortizationAuditModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AmortizationAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
