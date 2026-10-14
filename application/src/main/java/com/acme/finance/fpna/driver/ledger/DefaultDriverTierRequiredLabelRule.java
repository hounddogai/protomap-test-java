package com.acme.finance.fpna.driver.ledger;

import java.util.ArrayList;
import java.util.List;

public record DefaultDriverTierRequiredLabelRule(String message) implements DefaultDriverTierRule {
    @Override
    public List<String> check(DefaultDriverTier item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
