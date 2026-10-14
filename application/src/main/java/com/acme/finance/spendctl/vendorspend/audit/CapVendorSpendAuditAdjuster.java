package com.acme.finance.spendctl.vendorspend.audit;

public record CapVendorSpendAuditAdjuster(double cap) implements VendorSpendAuditFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VendorSpendAudit item, double value) {
        return Math.min(value, cap);
    }
}
