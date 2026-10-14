package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyTaxReturnReviewRequiredFiscalPeriodRule(String message) implements LegacyTaxReturnReviewRule {
    @Override
    public List<String> check(LegacyTaxReturnReview item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
