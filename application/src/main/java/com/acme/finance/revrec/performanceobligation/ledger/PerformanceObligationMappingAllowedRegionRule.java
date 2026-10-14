package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationMappingAllowedRegionRule(
        List<String> allowed) implements PerformanceObligationMappingRule {
    @Override
    public List<String> check(PerformanceObligationMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is stale", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
