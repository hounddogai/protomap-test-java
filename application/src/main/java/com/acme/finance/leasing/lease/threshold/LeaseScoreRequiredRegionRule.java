package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public record LeaseScoreRequiredRegionRule(String message) implements LeaseScoreRule {
    @Override
    public List<String> check(LeaseScore item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
