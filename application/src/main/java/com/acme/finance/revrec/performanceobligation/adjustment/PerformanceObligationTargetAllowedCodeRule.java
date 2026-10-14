package com.acme.finance.revrec.performanceobligation.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationTargetAllowedCodeRule(
        List<String> allowed) implements PerformanceObligationTargetRule {
    @Override
    public List<String> check(PerformanceObligationTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
