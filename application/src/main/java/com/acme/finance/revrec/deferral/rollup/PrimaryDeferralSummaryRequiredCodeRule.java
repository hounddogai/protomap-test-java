package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDeferralSummaryRequiredCodeRule(String message) implements PrimaryDeferralSummaryRule {
    @Override
    public List<String> check(PrimaryDeferralSummary item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
