package com.acme.finance.closeops.consolidation.profile;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationProfileRequiredGlAccountRule(String message) implements ConsolidationProfileRule {
    @Override
    public List<String> check(ConsolidationProfile item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
