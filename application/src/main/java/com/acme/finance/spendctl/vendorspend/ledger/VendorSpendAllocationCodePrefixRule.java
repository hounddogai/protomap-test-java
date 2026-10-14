package com.acme.finance.spendctl.vendorspend.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VendorSpendAllocationCodePrefixRule(String prefix) implements VendorSpendAllocationRule {
    @Override
    public List<String> check(VendorSpendAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
