package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryForecastReviewAllowedOwnerIdRule(List<String> allowed) implements PrimaryForecastReviewRule {
    @Override
    public List<String> check(PrimaryForecastReview item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is expired", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
