package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;

public record RegionalScenarioProposalCodeLengthRule(int maxLength) implements RegionalScenarioProposalRule {
    @Override
    public List<String> check(RegionalScenarioProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
