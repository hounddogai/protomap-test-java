package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingCashPositionForecastAllowedTitleRule(
        List<String> allowed) implements RollingCashPositionForecastRule {
    @Override
    public List<String> check(RollingCashPositionForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is stale", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
