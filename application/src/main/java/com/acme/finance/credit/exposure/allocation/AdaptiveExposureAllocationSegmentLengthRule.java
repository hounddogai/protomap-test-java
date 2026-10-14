package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveExposureAllocationSegmentLengthRule(int maxLength) implements AdaptiveExposureAllocationRule {
    @Override
    public List<String> check(AdaptiveExposureAllocation item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
