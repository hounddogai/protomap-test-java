package com.acme.finance.cashmgmt.pool.entry;

import java.util.ArrayList;
import java.util.List;

public record TieredPoolNoticeFxRateRangeRule(double min, double max) implements TieredPoolNoticeRule {
    @Override
    public List<String> check(TieredPoolNotice item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
