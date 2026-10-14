package com.acme.finance.revrec.performanceobligation.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationMetricAllowedTitleRule(
        List<String> allowed) implements PerformanceObligationMetricRule {
    @Override
    public List<String> check(PerformanceObligationMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is unknown", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
