package com.acme.finance.credit.rating.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record CappedRatingOverrideRequiredLabelRule(String message) implements CappedRatingOverrideRule {
    @Override
    public List<String> check(CappedRatingOverride item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
