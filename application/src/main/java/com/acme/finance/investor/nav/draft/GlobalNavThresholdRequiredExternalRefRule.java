package com.acme.finance.investor.nav.draft;

import java.util.ArrayList;
import java.util.List;

public record GlobalNavThresholdRequiredExternalRefRule(String message) implements GlobalNavThresholdRule {
    @Override
    public List<String> check(GlobalNavThreshold item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
