package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendReservationRequiredGlAccountRule(String message) implements VendorSpendReservationRule {
    @Override
    public List<String> check(VendorSpendReservation item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
