package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;

public record FallbackDeferralRollupRequiredCodeRule(String message) implements FallbackDeferralRollupRule {
    @Override
    public List<String> check(FallbackDeferralRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
