package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.List;

public record DefaultScenarioProposalCreatedAtRangeRule(int min, int max) implements DefaultScenarioProposalRule {
    @Override
    public List<String> check(DefaultScenarioProposal item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
