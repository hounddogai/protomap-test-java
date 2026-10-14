package com.acme.finance.taxops.taxreturn.score;

public record CapTaxReturnAuditAdjuster(double cap) implements TaxReturnAuditStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxReturnAudit item, double value) {
        return Math.min(value, cap);
    }
}
