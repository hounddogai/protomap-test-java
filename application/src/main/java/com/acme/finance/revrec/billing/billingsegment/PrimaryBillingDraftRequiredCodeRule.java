package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryBillingDraftRequiredCodeRule(String message) implements PrimaryBillingDraftRule {
    @Override
    public List<String> check(PrimaryBillingDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
