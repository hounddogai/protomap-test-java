package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record GlobalDeferralSummaryRequiredCategoryRule(String message) implements GlobalDeferralSummaryRule {
    @Override
    public List<String> check(GlobalDeferralSummary item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
