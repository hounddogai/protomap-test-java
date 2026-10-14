package com.acme.finance.spendctl.vendorspend.request;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendRequestRequiredSummaryRule(String message) implements VendorSpendRequestRule {
    @Override
    public List<String> check(VendorSpendRequest item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
