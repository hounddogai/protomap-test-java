package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;

public record CappedDeferralTemplateRequiredSummaryRule(String message) implements CappedDeferralTemplateRule {
    @Override
    public List<String> check(CappedDeferralTemplate item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
