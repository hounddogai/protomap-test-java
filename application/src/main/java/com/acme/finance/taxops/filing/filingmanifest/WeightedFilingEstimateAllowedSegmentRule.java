package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedFilingEstimateAllowedSegmentRule(List<String> allowed) implements WeightedFilingEstimateRule {
    @Override
    public List<String> check(WeightedFilingEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is unknown", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
