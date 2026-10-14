package com.acme.finance.spendctl.vendorspend.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVendorSpendAuditAdjuster(double step) implements VendorSpendAuditFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VendorSpendAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
