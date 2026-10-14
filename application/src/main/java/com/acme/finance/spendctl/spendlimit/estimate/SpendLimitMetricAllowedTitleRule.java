package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SpendLimitMetricAllowedTitleRule(List<String> allowed) implements SpendLimitMetricRule {
    @Override
    public List<String> check(SpendLimitMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is blocked", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
