package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public record PrimaryLeaseManifestEndsAtRangeRule(int min, int max) implements PrimaryLeaseManifestRule {
    @Override
    public List<String> check(PrimaryLeaseManifest item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
