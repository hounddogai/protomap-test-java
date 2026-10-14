package com.acme.finance.spendctl.vendorspend.exception;

import java.util.ArrayList;
import java.util.List;

public record LegacyVendorSpendRecordRequiredDescriptionRule(String message) implements LegacyVendorSpendRecordRule {
    @Override
    public List<String> check(LegacyVendorSpendRecord item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
