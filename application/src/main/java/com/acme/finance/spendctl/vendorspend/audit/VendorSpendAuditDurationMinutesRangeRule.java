package com.acme.finance.spendctl.vendorspend.audit;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendAuditDurationMinutesRangeRule(int min, int max) implements VendorSpendAuditRule {
    @Override
    public List<String> check(VendorSpendAudit item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
