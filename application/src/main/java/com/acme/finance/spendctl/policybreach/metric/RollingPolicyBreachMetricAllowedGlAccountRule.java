package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingPolicyBreachMetricAllowedGlAccountRule(
        List<String> allowed) implements RollingPolicyBreachMetricRule {
    @Override
    public List<String> check(RollingPolicyBreachMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is unknown", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
