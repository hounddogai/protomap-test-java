package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachTierRequiredChecksumRule(String message) implements LimitBreachTierRule {
    @Override
    public List<String> check(LimitBreachTier item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
