package com.acme.finance.spendctl.vendorspend.audit;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendAuditRules {
    private VendorSpendAuditRules() {}

    public static VendorSpendAuditValidator defaultVendorSpendAuditValidator() {
        return new VendorSpendAuditValidator(
                new ArrayList<>(List.of(
                        new VendorSpendAuditDurationMinutesRangeRule(64, 80),
                        new VendorSpendAuditOwnerIdLengthRule(32),
                        new VendorSpendAuditAllowedCodeRule(new ArrayList<>()),
                        new VendorSpendAuditCostCenterLengthRule(255))));
    }
}
