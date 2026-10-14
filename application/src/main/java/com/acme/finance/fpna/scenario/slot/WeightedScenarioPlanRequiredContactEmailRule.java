package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.List;

public record WeightedScenarioPlanRequiredContactEmailRule(String message) implements WeightedScenarioPlanRule {
    @Override
    public List<String> check(WeightedScenarioPlan item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
