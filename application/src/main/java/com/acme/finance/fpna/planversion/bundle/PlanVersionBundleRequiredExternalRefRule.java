package com.acme.finance.fpna.planversion.bundle;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionBundleRequiredExternalRefRule(String message) implements PlanVersionBundleRule {
    @Override
    public List<String> check(PlanVersionBundle item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
