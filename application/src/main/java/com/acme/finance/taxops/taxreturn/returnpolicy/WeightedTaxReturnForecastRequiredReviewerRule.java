package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;

public record WeightedTaxReturnForecastRequiredReviewerRule(String message) implements WeightedTaxReturnForecastRule {
    @Override
    public List<String> check(WeightedTaxReturnForecast item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
