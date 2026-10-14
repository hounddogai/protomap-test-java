package com.acme.finance.closeops.periodclose.score;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePeriodCloseScoreRequiredNameRule(String message) implements AdaptivePeriodCloseScoreRule {
    @Override
    public List<String> check(AdaptivePeriodCloseScore item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
