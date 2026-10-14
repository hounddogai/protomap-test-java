package com.acme.finance.spendctl.vendorspend.audit;

import java.util.Map;

public record NameVendorSpendAuditAdjuster(Map<String, Double> factors) implements VendorSpendAuditFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(VendorSpendAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
