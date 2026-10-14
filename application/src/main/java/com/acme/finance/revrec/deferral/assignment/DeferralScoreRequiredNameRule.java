package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.List;

public record DeferralScoreRequiredNameRule(String message) implements DeferralScoreRule {
    @Override
    public List<String> check(DeferralScore item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
