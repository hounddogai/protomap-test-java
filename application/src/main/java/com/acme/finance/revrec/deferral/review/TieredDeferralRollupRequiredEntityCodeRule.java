package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public record TieredDeferralRollupRequiredEntityCodeRule(String message) implements TieredDeferralRollupRule {
    @Override
    public List<String> check(TieredDeferralRollup item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
