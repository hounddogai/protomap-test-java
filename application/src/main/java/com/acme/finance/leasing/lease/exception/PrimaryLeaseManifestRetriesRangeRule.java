package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public record PrimaryLeaseManifestRetriesRangeRule(int min, int max) implements PrimaryLeaseManifestRule {
    @Override
    public List<String> check(PrimaryLeaseManifest item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
