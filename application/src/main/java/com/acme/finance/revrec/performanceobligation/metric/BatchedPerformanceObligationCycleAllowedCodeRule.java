package com.acme.finance.revrec.performanceobligation.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedPerformanceObligationCycleAllowedCodeRule(
        List<String> allowed) implements BatchedPerformanceObligationCycleRule {
    @Override
    public List<String> check(BatchedPerformanceObligationCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
