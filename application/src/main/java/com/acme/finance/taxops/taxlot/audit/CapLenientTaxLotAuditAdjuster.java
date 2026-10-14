package com.acme.finance.taxops.taxlot.audit;

public record CapLenientTaxLotAuditAdjuster(double cap) implements LenientTaxLotAuditAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientTaxLotAudit item, double value) {
        return Math.min(value, cap);
    }
}
