package com.acme.finance.fpna.headcountplan.ledger;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanMetricRequiredCodeRule(String message) implements HeadcountPlanMetricRule {
    @Override
    public List<String> check(HeadcountPlanMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
