package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public record BatchedExposureSegmentLabelLengthRule(int maxLength) implements BatchedExposureSegmentRule {
    @Override
    public List<String> check(BatchedExposureSegment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
