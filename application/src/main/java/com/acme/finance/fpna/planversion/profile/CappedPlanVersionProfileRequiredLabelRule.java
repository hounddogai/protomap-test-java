package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;

public record CappedPlanVersionProfileRequiredLabelRule(String message) implements CappedPlanVersionProfileRule {
    @Override
    public List<String> check(CappedPlanVersionProfile item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
