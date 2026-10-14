package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public record DistributionBatchRequiredOwnerIdRule(String message) implements DistributionBatchRule {
    @Override
    public List<String> check(DistributionBatch item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
