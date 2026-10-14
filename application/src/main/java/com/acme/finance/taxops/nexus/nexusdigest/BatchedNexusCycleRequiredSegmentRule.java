package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public record BatchedNexusCycleRequiredSegmentRule(String message) implements BatchedNexusCycleRule {
    @Override
    public List<String> check(BatchedNexusCycle item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
