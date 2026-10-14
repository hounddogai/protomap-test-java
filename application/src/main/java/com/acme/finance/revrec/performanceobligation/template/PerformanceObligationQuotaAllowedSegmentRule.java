package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationQuotaAllowedSegmentRule(
        List<String> allowed) implements PerformanceObligationQuotaRule {
    @Override
    public List<String> check(PerformanceObligationQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is unknown", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
