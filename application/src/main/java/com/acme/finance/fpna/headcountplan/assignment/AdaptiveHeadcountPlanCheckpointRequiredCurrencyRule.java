package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveHeadcountPlanCheckpointRequiredCurrencyRule(
        String message) implements AdaptiveHeadcountPlanCheckpointRule {
    @Override
    public List<String> check(AdaptiveHeadcountPlanCheckpoint item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
