package com.acme.finance.credit.creditline.lineplan;

public record PercentCreditLineAuditAdjuster(double percent) implements CreditLineAuditStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CreditLineAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
