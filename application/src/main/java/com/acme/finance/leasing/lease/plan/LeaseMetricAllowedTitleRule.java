package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LeaseMetricAllowedTitleRule(List<String> allowed) implements LeaseMetricRule {
    @Override
    public List<String> check(LeaseMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is not allowed", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
