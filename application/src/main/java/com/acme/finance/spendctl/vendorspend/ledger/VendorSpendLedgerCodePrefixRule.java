package com.acme.finance.spendctl.vendorspend.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VendorSpendLedgerCodePrefixRule(String prefix) implements VendorSpendLedgerRule {
    @Override
    public List<String> check(VendorSpendLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
