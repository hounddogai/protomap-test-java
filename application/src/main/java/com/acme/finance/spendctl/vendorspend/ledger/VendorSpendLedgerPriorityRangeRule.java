package com.acme.finance.spendctl.vendorspend.ledger;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendLedgerPriorityRangeRule(int min, int max) implements VendorSpendLedgerRule {
    @Override
    public List<String> check(VendorSpendLedger item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
