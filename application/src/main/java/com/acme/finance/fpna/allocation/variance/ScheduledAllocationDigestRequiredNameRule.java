package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAllocationDigestRequiredNameRule(String message) implements ScheduledAllocationDigestRule {
    @Override
    public List<String> check(ScheduledAllocationDigest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
