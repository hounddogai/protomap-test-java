package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public record CappedDeferralTierRequiredExternalRefRule(String message) implements CappedDeferralTierRule {
    @Override
    public List<String> check(CappedDeferralTier item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
