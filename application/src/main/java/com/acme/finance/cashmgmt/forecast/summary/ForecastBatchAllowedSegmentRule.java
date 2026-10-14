package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ForecastBatchAllowedSegmentRule(List<String> allowed) implements ForecastBatchRule {
    @Override
    public List<String> check(ForecastBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is unknown", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
