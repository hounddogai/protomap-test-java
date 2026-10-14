package com.acme.finance.taxops.provision.provisionprofile;

import java.util.ArrayList;
import java.util.List;

public record ProvisionAdjustmentBookingDateRangeRule(int min, int max) implements ProvisionAdjustmentRule {
    @Override
    public List<String> check(ProvisionAdjustment item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
