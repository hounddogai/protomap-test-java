package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalVendorSpendLedgerAllowedNameRule(List<String> allowed) implements RegionalVendorSpendLedgerRule {
    @Override
    public List<String> check(RegionalVendorSpendLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is duplicated", item.getName())));
        }
        return new ArrayList<>();
    }
}
