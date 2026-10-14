package com.acme.finance.spendctl.vendorspend.audit;

public record VendorSpendAuditUpdatedAtOffsetAdjuster(double weight) implements VendorSpendAuditFactor {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(VendorSpendAudit item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
