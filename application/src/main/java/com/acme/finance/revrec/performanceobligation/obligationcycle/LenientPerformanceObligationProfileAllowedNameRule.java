package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientPerformanceObligationProfileAllowedNameRule(
        List<String> allowed) implements LenientPerformanceObligationProfileRule {
    @Override
    public List<String> check(LenientPerformanceObligationProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is inconsistent", item.getName())));
        }
        return new ArrayList<>();
    }
}
