package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackPerformanceObligationClaimAllowedRegionRule(
        List<String> allowed) implements FallbackPerformanceObligationClaimRule {
    @Override
    public List<String> check(FallbackPerformanceObligationClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is below minimum", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
