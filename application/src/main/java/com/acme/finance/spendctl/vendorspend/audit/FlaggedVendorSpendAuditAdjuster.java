package com.acme.finance.spendctl.vendorspend.audit;

import com.acme.finance.kit.flags.Registry;

public record FlaggedVendorSpendAuditAdjuster(
        Registry flags,
        String flag,
        double percent) implements VendorSpendAuditFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(VendorSpendAudit item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
