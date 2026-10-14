package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public record ScenarioClaimRequiredTitleRule(String message) implements ScenarioClaimRule {
    @Override
    public List<String> check(ScenarioClaim item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
