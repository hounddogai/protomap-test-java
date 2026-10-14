package com.acme.finance.fpna.driver.ledger;

import java.util.ArrayList;
import java.util.List;

public record DefaultDriverTierRevisionRangeRule(int min, int max) implements DefaultDriverTierRule {
    @Override
    public List<String> check(DefaultDriverTier item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
