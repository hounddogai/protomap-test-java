package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;

public record RegionalVendorSpendReservationRequiredInvoiceRefRule(
        String message) implements RegionalVendorSpendReservationRule {
    @Override
    public List<String> check(RegionalVendorSpendReservation item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
