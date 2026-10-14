package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.List;

public record LenientVendorSpendBaselineRequiredLabelRule(String message) implements LenientVendorSpendBaselineRule {
    @Override
    public List<String> check(LenientVendorSpendBaseline item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
