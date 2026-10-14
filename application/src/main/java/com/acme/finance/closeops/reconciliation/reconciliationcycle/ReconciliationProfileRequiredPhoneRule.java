package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationProfileRequiredPhoneRule(String message) implements ReconciliationProfileRule {
    @Override
    public List<String> check(ReconciliationProfile item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
