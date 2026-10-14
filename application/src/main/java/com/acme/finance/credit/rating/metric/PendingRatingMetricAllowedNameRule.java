package com.acme.finance.credit.rating.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingRatingMetricAllowedNameRule(List<String> allowed) implements PendingRatingMetricRule {
    @Override
    public List<String> check(PendingRatingMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is unknown", item.getName())));
        }
        return new ArrayList<>();
    }
}
