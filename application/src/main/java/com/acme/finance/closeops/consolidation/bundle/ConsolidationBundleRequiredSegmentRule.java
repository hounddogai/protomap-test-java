package com.acme.finance.closeops.consolidation.bundle;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationBundleRequiredSegmentRule(String message) implements ConsolidationBundleRule {
    @Override
    public List<String> check(ConsolidationBundle item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
