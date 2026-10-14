package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public record StrictBillingSlotRequiredExternalRefRule(String message) implements StrictBillingSlotRule {
    @Override
    public List<String> check(StrictBillingSlot item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
