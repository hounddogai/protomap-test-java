package com.acme.finance.fpna.planversion.proposal;

import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionForecastRequiredTitleRule(String message) implements ManualPlanVersionForecastRule {
    @Override
    public List<String> check(ManualPlanVersionForecast item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
