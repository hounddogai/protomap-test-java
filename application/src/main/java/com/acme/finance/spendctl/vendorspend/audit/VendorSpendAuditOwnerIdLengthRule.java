package com.acme.finance.spendctl.vendorspend.audit;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendAuditOwnerIdLengthRule(int maxLength) implements VendorSpendAuditRule {
    @Override
    public List<String> check(VendorSpendAudit item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
