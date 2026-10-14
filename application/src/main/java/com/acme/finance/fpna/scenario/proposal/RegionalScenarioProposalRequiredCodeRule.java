package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;

public record RegionalScenarioProposalRequiredCodeRule(String message) implements RegionalScenarioProposalRule {
    @Override
    public List<String> check(RegionalScenarioProposal item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
