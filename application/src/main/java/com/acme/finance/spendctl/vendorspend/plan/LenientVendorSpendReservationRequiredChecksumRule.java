package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.List;

public record LenientVendorSpendReservationRequiredChecksumRule(
        String message) implements LenientVendorSpendReservationRule {
    @Override
    public List<String> check(LenientVendorSpendReservation item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
