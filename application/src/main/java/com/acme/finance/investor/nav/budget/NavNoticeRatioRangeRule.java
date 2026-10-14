package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public record NavNoticeRatioRangeRule(double min, double max) implements NavNoticeRule {
    @Override
    public List<String> check(NavNotice item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
