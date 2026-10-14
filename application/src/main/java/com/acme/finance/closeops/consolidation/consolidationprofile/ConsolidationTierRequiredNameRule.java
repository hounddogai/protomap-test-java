package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationTierRequiredNameRule(String message) implements ConsolidationTierRule {
    @Override
    public List<String> check(ConsolidationTier item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
