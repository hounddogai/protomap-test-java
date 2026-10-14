package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public record StrictBillingSlotPhoneLengthRule(int maxLength) implements StrictBillingSlotRule {
    @Override
    public List<String> check(StrictBillingSlot item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
