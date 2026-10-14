package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;

public record TieredNavThresholdRequiredNameRule(String message) implements TieredNavThresholdRule {
    @Override
    public List<String> check(TieredNavThreshold item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
