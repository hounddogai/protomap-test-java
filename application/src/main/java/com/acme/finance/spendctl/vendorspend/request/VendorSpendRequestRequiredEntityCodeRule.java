package com.acme.finance.spendctl.vendorspend.request;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendRequestRequiredEntityCodeRule(String message) implements VendorSpendRequestRule {
    @Override
    public List<String> check(VendorSpendRequest item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
