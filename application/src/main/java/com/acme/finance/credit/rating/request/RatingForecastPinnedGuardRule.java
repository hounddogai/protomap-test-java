package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.List;

public record RatingForecastPinnedGuardRule(int limit) implements RatingForecastRule {
    @Override
    public List<String> check(RatingForecast item) {
        if (item.isPinned() && item.getBatchSize() > limit) {
            return new ArrayList<>(List.of(
                    String.format("batch size %s exceeds %s while pinned", item.getBatchSize(), limit)));
        }
        return new ArrayList<>();
    }
}
