package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationThresholdAllowedCategoryRule(
        List<String> allowed) implements PerformanceObligationThresholdRule {
    @Override
    public List<String> check(PerformanceObligationThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is expired", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
