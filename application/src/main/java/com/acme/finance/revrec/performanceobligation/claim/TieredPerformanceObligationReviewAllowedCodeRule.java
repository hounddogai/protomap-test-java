package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredPerformanceObligationReviewAllowedCodeRule(
        List<String> allowed) implements TieredPerformanceObligationReviewRule {
    @Override
    public List<String> check(TieredPerformanceObligationReview item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
