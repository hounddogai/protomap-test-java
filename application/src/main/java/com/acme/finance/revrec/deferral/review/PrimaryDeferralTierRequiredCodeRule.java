package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDeferralTierRequiredCodeRule(String message) implements PrimaryDeferralTierRule {
    @Override
    public List<String> check(PrimaryDeferralTier item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
