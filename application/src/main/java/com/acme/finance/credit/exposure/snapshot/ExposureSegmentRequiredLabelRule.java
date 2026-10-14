package com.acme.finance.credit.exposure.snapshot;

import java.util.ArrayList;
import java.util.List;

public record ExposureSegmentRequiredLabelRule(String message) implements ExposureSegmentRule {
    @Override
    public List<String> check(ExposureSegment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
