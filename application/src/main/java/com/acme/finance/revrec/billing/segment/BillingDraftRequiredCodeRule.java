package com.acme.finance.revrec.billing.segment;

import java.util.ArrayList;
import java.util.List;

public record BillingDraftRequiredCodeRule(String message) implements BillingDraftRule {
    @Override
    public List<String> check(BillingDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
