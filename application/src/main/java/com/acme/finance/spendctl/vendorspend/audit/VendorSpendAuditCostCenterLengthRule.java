package com.acme.finance.spendctl.vendorspend.audit;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendAuditCostCenterLengthRule(int maxLength) implements VendorSpendAuditRule {
    @Override
    public List<String> check(VendorSpendAudit item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
