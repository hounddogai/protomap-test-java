package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;

public record RegionalVendorSpendReservationRegionLengthRule(
        int maxLength) implements RegionalVendorSpendReservationRule {
    @Override
    public List<String> check(RegionalVendorSpendReservation item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
