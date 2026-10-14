package com.acme.finance.credit.exposure.manifest;

import java.util.ArrayList;
import java.util.List;

public record TieredExposureAllocationSegmentLengthRule(int maxLength) implements TieredExposureAllocationRule {
    @Override
    public List<String> check(TieredExposureAllocation item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
