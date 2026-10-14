package com.acme.finance.revrec.performanceobligation.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationEntryAllowedNameRule(
        List<String> allowed) implements PerformanceObligationEntryRule {
    @Override
    public List<String> check(PerformanceObligationEntry item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is above maximum", item.getName())));
        }
        return new ArrayList<>();
    }
}
