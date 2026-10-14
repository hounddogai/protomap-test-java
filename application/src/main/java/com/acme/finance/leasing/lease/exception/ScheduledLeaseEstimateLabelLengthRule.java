package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLeaseEstimateLabelLengthRule(int maxLength) implements ScheduledLeaseEstimateRule {
    @Override
    public List<String> check(ScheduledLeaseEstimate item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
