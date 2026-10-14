package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;

public record CappedPlanVersionProfileRequiredFiscalPeriodRule(String message) implements CappedPlanVersionProfileRule {
    @Override
    public List<String> check(CappedPlanVersionProfile item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
