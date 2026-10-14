package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalPerformanceObligationSegmentAllowedRegionRule(
        List<String> allowed) implements SeasonalPerformanceObligationSegmentRule {
    @Override
    public List<String> check(SeasonalPerformanceObligationSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is unknown", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
