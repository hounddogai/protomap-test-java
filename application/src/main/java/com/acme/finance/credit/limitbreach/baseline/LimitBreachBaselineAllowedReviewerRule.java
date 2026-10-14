package com.acme.finance.credit.limitbreach.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LimitBreachBaselineAllowedReviewerRule(List<String> allowed) implements LimitBreachBaselineRule {
    @Override
    public List<String> check(LimitBreachBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is stale", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
