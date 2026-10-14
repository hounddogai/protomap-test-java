package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendDigestRequiredCounterpartyRule(String message) implements VendorSpendDigestRule {
    @Override
    public List<String> check(VendorSpendDigest item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
