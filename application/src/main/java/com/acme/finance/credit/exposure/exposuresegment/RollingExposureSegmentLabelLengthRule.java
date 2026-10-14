package com.acme.finance.credit.exposure.exposuresegment;

import java.util.ArrayList;
import java.util.List;

public record RollingExposureSegmentLabelLengthRule(int maxLength) implements RollingExposureSegmentRule {
    @Override
    public List<String> check(RollingExposureSegment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
