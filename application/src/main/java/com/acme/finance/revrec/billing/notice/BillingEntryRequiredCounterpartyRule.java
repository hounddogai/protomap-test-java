package com.acme.finance.revrec.billing.notice;

import java.util.ArrayList;
import java.util.List;

public record BillingEntryRequiredCounterpartyRule(String message) implements BillingEntryRule {
    @Override
    public List<String> check(BillingEntry item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
