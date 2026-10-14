package com.acme.finance.leasing.lease.leasethreshold;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLeaseThresholdSegmentLengthRule(int maxLength) implements SeasonalLeaseThresholdRule {
    @Override
    public List<String> check(SeasonalLeaseThreshold item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
