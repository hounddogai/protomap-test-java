package com.acme.finance.leasing.renewal.review;

import java.util.ArrayList;
import java.util.List;

public record PendingRenewalCheckpointRequiredLocaleRule(String message) implements PendingRenewalCheckpointRule {
    @Override
    public List<String> check(PendingRenewalCheckpoint item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
