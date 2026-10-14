package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptivePerformanceObligationPolicyAllowedCodeRule(
        List<String> allowed) implements AdaptivePerformanceObligationPolicyRule {
    @Override
    public List<String> check(AdaptivePerformanceObligationPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
