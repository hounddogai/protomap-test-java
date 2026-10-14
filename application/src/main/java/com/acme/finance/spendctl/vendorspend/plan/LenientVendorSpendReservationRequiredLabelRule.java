package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.List;

public record LenientVendorSpendReservationRequiredLabelRule(
        String message) implements LenientVendorSpendReservationRule {
    @Override
    public List<String> check(LenientVendorSpendReservation item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
