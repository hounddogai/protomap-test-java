package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalDeferralScoreRequiredLabelRule(String message) implements GlobalDeferralScoreRule {
    @Override
    public List<String> check(GlobalDeferralScore item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
