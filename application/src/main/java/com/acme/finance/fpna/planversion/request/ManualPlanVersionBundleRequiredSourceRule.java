package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionBundleRequiredSourceRule(String message) implements ManualPlanVersionBundleRule {
    @Override
    public List<String> check(ManualPlanVersionBundle item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
