package com.acme.finance.taxops.withholding.forecast;

import java.util.ArrayList;
import java.util.List;

public record WithholdingForecastRequiredReviewerRule(String message) implements WithholdingForecastRule {
    @Override
    public List<String> check(WithholdingForecast item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
