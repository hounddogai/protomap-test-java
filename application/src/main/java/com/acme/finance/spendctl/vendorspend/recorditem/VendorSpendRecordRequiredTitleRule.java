package com.acme.finance.spendctl.vendorspend.recorditem;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendRecordRequiredTitleRule(String message) implements VendorSpendRecordRule {
    @Override
    public List<String> check(VendorSpendRecord item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
