package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public record TieredDriverBaselineRequiredSummaryRule(String message) implements TieredDriverBaselineRule {
    @Override
    public List<String> check(TieredDriverBaseline item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
