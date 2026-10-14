package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CashPositionMetricAllowedTitleRule(List<String> allowed) implements CashPositionMetricRule {
    @Override
    public List<String> check(CashPositionMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is too long", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
