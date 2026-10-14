package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnMetricAllowedSegmentRule(List<String> allowed) implements StatutoryReturnMetricRule {
    @Override
    public List<String> check(StatutoryReturnMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is above maximum", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
