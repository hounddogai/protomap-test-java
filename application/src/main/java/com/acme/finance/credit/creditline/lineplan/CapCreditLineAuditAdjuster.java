package com.acme.finance.credit.creditline.lineplan;

public record CapCreditLineAuditAdjuster(double cap) implements CreditLineAuditStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineAudit item, double value) {
        return Math.min(value, cap);
    }
}
