package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationWindowAllowedCostCenterRule(
        List<String> allowed) implements PerformanceObligationWindowRule {
    @Override
    public List<String> check(PerformanceObligationWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is stale", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
