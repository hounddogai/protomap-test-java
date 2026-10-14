package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingMappingRequiredNameRule(String message) implements AdaptiveRatingMappingRule {
    @Override
    public List<String> check(AdaptiveRatingMapping item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
