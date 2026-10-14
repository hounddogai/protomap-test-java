package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLeaseEstimateRequiredUnitRule(String message) implements ScheduledLeaseEstimateRule {
    @Override
    public List<String> check(ScheduledLeaseEstimate item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
