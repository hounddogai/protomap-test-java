package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public record LeaseScoreRegionLengthRule(int maxLength) implements LeaseScoreRule {
    @Override
    public List<String> check(LeaseScore item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
