package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public record PrimaryLeaseManifestRequiredReviewerRule(String message) implements PrimaryLeaseManifestRule {
    @Override
    public List<String> check(PrimaryLeaseManifest item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
