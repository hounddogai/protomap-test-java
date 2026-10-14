package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedPerformanceObligationTargetAllowedLabelRule(
        List<String> allowed) implements BatchedPerformanceObligationTargetRule {
    @Override
    public List<String> check(BatchedPerformanceObligationTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is unknown", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
