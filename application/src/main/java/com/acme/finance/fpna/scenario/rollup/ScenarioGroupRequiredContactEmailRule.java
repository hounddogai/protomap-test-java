package com.acme.finance.fpna.scenario.rollup;

import java.util.ArrayList;
import java.util.List;

public record ScenarioGroupRequiredContactEmailRule(String message) implements ScenarioGroupRule {
    @Override
    public List<String> check(ScenarioGroup item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
