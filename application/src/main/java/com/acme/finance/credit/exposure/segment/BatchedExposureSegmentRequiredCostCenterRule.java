package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public record BatchedExposureSegmentRequiredCostCenterRule(String message) implements BatchedExposureSegmentRule {
    @Override
    public List<String> check(BatchedExposureSegment item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
