package com.acme.finance.closeops.accrual.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AccrualMetricAllowedRegionRule(List<String> allowed) implements AccrualMetricRule {
    @Override
    public List<String> check(AccrualMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is out of range", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
