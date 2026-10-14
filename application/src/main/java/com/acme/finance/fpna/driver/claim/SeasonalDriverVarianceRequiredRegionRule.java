package com.acme.finance.fpna.driver.claim;

import java.util.ArrayList;
import java.util.List;

public record SeasonalDriverVarianceRequiredRegionRule(String message) implements SeasonalDriverVarianceRule {
    @Override
    public List<String> check(SeasonalDriverVariance item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
