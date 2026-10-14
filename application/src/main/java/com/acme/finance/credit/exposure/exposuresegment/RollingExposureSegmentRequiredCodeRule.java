package com.acme.finance.credit.exposure.exposuresegment;

import java.util.ArrayList;
import java.util.List;

public record RollingExposureSegmentRequiredCodeRule(String message) implements RollingExposureSegmentRule {
    @Override
    public List<String> check(RollingExposureSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
