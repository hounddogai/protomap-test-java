package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionReviewRequiredFiscalPeriodRule(String message) implements PlanVersionReviewRule {
    @Override
    public List<String> check(PlanVersionReview item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
