package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record RatingPlanRequiredCountryRule(String message) implements RatingPlanRule {
    @Override
    public List<String> check(RatingPlan item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
