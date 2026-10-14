package com.acme.finance.revrec.performanceobligation.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptivePerformanceObligationClaimAllowedLabelRule(
        List<String> allowed) implements AdaptivePerformanceObligationClaimRule {
    @Override
    public List<String> check(AdaptivePerformanceObligationClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is above maximum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
