package com.acme.finance.spendctl.vendorspend.review;

import java.util.ArrayList;
import java.util.List;

public record RegionalVendorSpendLedgerRequiredTimezoneRule(String message) implements RegionalVendorSpendLedgerRule {
    @Override
    public List<String> check(RegionalVendorSpendLedger item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
