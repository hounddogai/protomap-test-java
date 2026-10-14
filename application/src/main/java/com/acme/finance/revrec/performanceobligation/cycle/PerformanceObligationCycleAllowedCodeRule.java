package com.acme.finance.revrec.performanceobligation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationCycleAllowedCodeRule(
        List<String> allowed) implements PerformanceObligationCycleRule {
    @Override
    public List<String> check(PerformanceObligationCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
