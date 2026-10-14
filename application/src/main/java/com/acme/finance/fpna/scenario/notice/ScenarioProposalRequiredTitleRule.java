package com.acme.finance.fpna.scenario.notice;

import java.util.ArrayList;
import java.util.List;

public record ScenarioProposalRequiredTitleRule(String message) implements ScenarioProposalRule {
    @Override
    public List<String> check(ScenarioProposal item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
