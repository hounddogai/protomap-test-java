package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public record BatchedExposureSegmentRequiredCodeRule(String message) implements BatchedExposureSegmentRule {
    @Override
    public List<String> check(BatchedExposureSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
