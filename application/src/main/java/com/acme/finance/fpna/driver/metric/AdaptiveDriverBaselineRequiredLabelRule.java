package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDriverBaselineRequiredLabelRule(String message) implements AdaptiveDriverBaselineRule {
    @Override
    public List<String> check(AdaptiveDriverBaseline item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
