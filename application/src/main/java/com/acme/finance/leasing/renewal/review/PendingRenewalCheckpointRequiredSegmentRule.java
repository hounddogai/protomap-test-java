package com.acme.finance.leasing.renewal.review;

import java.util.ArrayList;
import java.util.List;

public record PendingRenewalCheckpointRequiredSegmentRule(String message) implements PendingRenewalCheckpointRule {
    @Override
    public List<String> check(PendingRenewalCheckpoint item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
