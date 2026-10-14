package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LimitBreachMetricAllowedCodeRule(List<String> allowed) implements LimitBreachMetricRule {
    @Override
    public List<String> check(LimitBreachMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
