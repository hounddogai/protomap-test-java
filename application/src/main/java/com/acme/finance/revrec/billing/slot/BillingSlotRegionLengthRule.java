package com.acme.finance.revrec.billing.slot;

import java.util.ArrayList;
import java.util.List;

public record BillingSlotRegionLengthRule(int maxLength) implements BillingSlotRule {
    @Override
    public List<String> check(BillingSlot item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
