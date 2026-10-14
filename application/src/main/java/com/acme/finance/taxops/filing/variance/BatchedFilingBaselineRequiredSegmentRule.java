package com.acme.finance.taxops.filing.variance;

import java.util.ArrayList;
import java.util.List;

public record BatchedFilingBaselineRequiredSegmentRule(String message) implements BatchedFilingBaselineRule {
    @Override
    public List<String> check(BatchedFilingBaseline item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
