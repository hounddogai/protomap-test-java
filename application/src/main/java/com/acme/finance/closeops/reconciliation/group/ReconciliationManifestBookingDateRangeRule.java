package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationManifestBookingDateRangeRule(int min, int max) implements ReconciliationManifestRule {
    @Override
    public List<String> check(ReconciliationManifest item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
