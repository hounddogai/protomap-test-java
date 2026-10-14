package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanForecastRequiredRegionRule(String message) implements HeadcountPlanForecastRule {
    @Override
    public List<String> check(HeadcountPlanForecast item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
