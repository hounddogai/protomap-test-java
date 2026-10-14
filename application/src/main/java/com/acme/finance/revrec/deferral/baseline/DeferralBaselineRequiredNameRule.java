package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public record DeferralBaselineRequiredNameRule(String message) implements DeferralBaselineRule {
    @Override
    public List<String> check(DeferralBaseline item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
