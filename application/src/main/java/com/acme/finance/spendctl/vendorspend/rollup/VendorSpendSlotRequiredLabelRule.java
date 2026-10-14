package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendSlotRequiredLabelRule(String message) implements VendorSpendSlotRule {
    @Override
    public List<String> check(VendorSpendSlot item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
