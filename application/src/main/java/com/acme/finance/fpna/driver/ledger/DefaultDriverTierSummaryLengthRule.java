package com.acme.finance.fpna.driver.ledger;

import java.util.ArrayList;
import java.util.List;

public record DefaultDriverTierSummaryLengthRule(int maxLength) implements DefaultDriverTierRule {
    @Override
    public List<String> check(DefaultDriverTier item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
