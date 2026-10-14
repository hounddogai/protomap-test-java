package com.acme.finance.credit.covenant.preference;

import java.util.ArrayList;
import java.util.List;

public record ManualCovenantTierRequiredCodeRule(String message) implements ManualCovenantTierRule {
    @Override
    public List<String> check(ManualCovenantTier item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
