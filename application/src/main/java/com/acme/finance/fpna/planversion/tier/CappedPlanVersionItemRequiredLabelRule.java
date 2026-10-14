package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public record CappedPlanVersionItemRequiredLabelRule(String message) implements CappedPlanVersionItemRule {
    @Override
    public List<String> check(CappedPlanVersionItem item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
