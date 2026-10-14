package com.acme.finance.revrec.billing.notice;

import java.util.ArrayList;
import java.util.List;

public record BillingEntryRequiredLabelRule(String message) implements BillingEntryRule {
    @Override
    public List<String> check(BillingEntry item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
