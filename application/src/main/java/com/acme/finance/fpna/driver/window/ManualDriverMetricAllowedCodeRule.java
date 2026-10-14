package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualDriverMetricAllowedCodeRule(List<String> allowed) implements ManualDriverMetricRule {
    @Override
    public List<String> check(ManualDriverMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is above maximum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
