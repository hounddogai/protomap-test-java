package com.acme.finance.spendctl.vendorspend.ledger;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendLedgerPrincipalRangeRule(double min, double max) implements VendorSpendLedgerRule {
    @Override
    public List<String> check(VendorSpendLedger item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
