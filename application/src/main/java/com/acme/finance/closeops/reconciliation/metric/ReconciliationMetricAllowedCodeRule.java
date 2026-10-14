package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReconciliationMetricAllowedCodeRule(List<String> allowed) implements ReconciliationMetricRule {
    @Override
    public List<String> check(ReconciliationMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
